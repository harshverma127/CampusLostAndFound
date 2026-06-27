package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.ActivityDtos.ActivityResponse;
import com.harsh.campuslostfound.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {
    private final ActivityService activityService;

    @GetMapping("/me")
    public List<ActivityResponse> myActivity() {
        return activityService.myActivity();
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<ActivityResponse> allActivity() {
        return activityService.allActivity();
    }
}
