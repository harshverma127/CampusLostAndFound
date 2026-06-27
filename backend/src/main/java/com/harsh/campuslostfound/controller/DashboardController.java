package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.DashboardDtos.AdminDashboard;
import com.harsh.campuslostfound.dto.DashboardDtos.StudentDashboard;
import com.harsh.campuslostfound.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/student")
    public StudentDashboard student() {
        return dashboardService.studentDashboard();
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public AdminDashboard admin() {
        return dashboardService.adminDashboard();
    }
}
