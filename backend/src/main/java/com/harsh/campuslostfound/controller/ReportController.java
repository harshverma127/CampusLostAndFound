package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.WorkflowDtos.ReportRequest;
import com.harsh.campuslostfound.entity.Report;
import com.harsh.campuslostfound.service.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;

    @PostMapping
    public Report create(@Valid @RequestBody ReportRequest request) {
        return reportService.create(request);
    }
}
