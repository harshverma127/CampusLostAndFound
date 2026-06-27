package com.harsh.campuslostfound.dto;

import com.harsh.campuslostfound.dto.ItemDtos.ItemResponse;
import com.harsh.campuslostfound.dto.WorkflowDtos.ClaimResponse;

import java.util.List;
import java.util.Map;

public final class DashboardDtos {
    private DashboardDtos() {
    }

    public record StudentDashboard(
            long lostItems,
            long foundItems,
            long claimsSubmitted,
            long claimsApproved,
            List<ItemResponse> recentLostItems,
            List<ItemResponse> recentFoundItems,
            List<ClaimResponse> recentClaims
    ) {
    }

    public record AdminDashboard(
            long totalUsers,
            long totalItems,
            long totalLostItems,
            long totalFoundItems,
            long totalClaims,
            long totalReturnedItems,
            long recoveredItems,
            long pendingClaims,
            Map<String, Long> popularCategories,
            Map<String, Long> mostActiveUsers,
            Map<String, Long> monthlyStatistics
    ) {
    }
}
