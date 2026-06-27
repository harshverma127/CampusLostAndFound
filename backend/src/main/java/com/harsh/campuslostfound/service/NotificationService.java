package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.entity.Notification;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import com.harsh.campuslostfound.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public void send(User user, String title, String message) {
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setTitle(title);
        notification.setMessage(message);
        notificationRepository.save(notification);
    }

    public List<Notification> mine() {
        return notificationRepository.findByUserOrderByCreatedAtDesc(currentUser());
    }

    public void markRead(Long id) {
        Notification notification = notificationRepository.findById(id).orElseThrow();
        notification.setRead(true);
        notificationRepository.save(notification);
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }
}
