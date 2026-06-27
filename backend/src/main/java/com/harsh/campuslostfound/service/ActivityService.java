package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.ActivityDtos.ActivityResponse;
import com.harsh.campuslostfound.entity.ActivityLog;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.repository.ActivityLogRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityLogRepository activityLogRepository;
    private final UserRepository userRepository;

    public void log(User user, String action, String details) {
        ActivityLog log = new ActivityLog();
        log.setUser(user);
        log.setAction(action);
        log.setDetails(details);
        activityLogRepository.save(log);
    }

    public List<ActivityResponse> myActivity() {
        return activityLogRepository.findTop20ByUserOrderByCreatedAtDesc(currentUser())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ActivityResponse> allActivity() {
        return activityLogRepository.findTop100ByOrderByCreatedAtDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ActivityResponse toResponse(ActivityLog log) {
        return new ActivityResponse(
                log.getId(),
                log.getUser().getName(),
                log.getAction(),
                log.getDetails(),
                log.getCreatedAt()
        );
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }
}
