package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.WorkflowDtos.ReportRequest;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.Report;
import com.harsh.campuslostfound.entity.ReportStatus;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.ResourceNotFoundException;
import com.harsh.campuslostfound.repository.ItemRepository;
import com.harsh.campuslostfound.repository.ReportRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public Report create(ReportRequest request) {
        Item item = itemRepository.findById(request.itemId()).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        Report report = new Report();
        report.setItem(item);
        report.setReporter(currentUser());
        report.setReason(request.reason());
        return reportRepository.save(report);
    }

    public List<Report> all() {
        return reportRepository.findAll();
    }

    public Report updateStatus(Long id, ReportStatus status) {
        Report report = reportRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Report not found."));
        report.setStatus(status);
        return reportRepository.save(report);
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }
}
