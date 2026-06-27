package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.AuthDtos.UserResponse;
import com.harsh.campuslostfound.entity.Report;
import com.harsh.campuslostfound.entity.ReportStatus;
import com.harsh.campuslostfound.repository.ActivityLogRepository;
import com.harsh.campuslostfound.entity.ActivityLog;
import com.harsh.campuslostfound.service.ReportService;
import com.harsh.campuslostfound.service.ItemService;
import com.harsh.campuslostfound.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;
    private final ReportService reportService;
    private final ItemService itemService;
    private final ActivityLogRepository activityLogRepository;

    @GetMapping("/users")
    public List<UserResponse> users() {
        return userService.allUsers();
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable Long id) {
        itemService.delete(id);
    }

    @GetMapping("/reports")
    public List<Report> reports() {
        return reportService.all();
    }

    @PutMapping("/reports/{id}")
    public Report updateReport(@PathVariable Long id, @RequestParam ReportStatus status) {
        return reportService.updateStatus(id, status);
    }

    @GetMapping("/activity")
    public List<ActivityLog> activity() {
        return activityLogRepository.findTop100ByOrderByCreatedAtDesc();
    }
}
