package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.WorkflowDtos.ClaimRequest;
import com.harsh.campuslostfound.dto.WorkflowDtos.ClaimResponse;
import com.harsh.campuslostfound.service.ClaimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {
    private final ClaimService claimService;

    @PostMapping
    public ClaimResponse submit(@Valid @RequestBody ClaimRequest request) {
        return claimService.submit(request);
    }

    @GetMapping("/my")
    public List<ClaimResponse> myClaims() {
        return claimService.myClaims();
    }

    @GetMapping("/received")
    public List<ClaimResponse> receivedClaims() {
        return claimService.receivedClaims();
    }

    @PutMapping("/{id}/approve")
    public ClaimResponse approve(@PathVariable Long id) {
        return claimService.approve(id);
    }

    @PutMapping("/{id}/reject")
    public ClaimResponse reject(@PathVariable Long id) {
        return claimService.reject(id);
    }
}
