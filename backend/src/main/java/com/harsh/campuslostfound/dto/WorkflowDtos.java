package com.harsh.campuslostfound.dto;

import com.harsh.campuslostfound.entity.ClaimStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public final class WorkflowDtos {
    private WorkflowDtos() {
    }

    public record ClaimRequest(@NotNull Long itemId, @NotBlank @Size(max = 1200) String message, @Size(max = 500) String proofImageUrl) {
    }

    public record ClaimResponse(Long id, Long itemId, String itemTitle, String claimantName, String ownerName, String message, ClaimStatus status, Instant createdAt) {
    }

    public record MessageRequest(@NotNull Long itemId, @NotNull Long recipientId, @NotBlank @Size(max = 1000) String body) {
    }

    public record MessageResponse(Long id, Long conversationId, String senderName, String body, boolean readByRecipient, Instant createdAt) {
    }

    public record NotificationResponse(Long id, String title, String message, boolean read, Instant createdAt) {
    }

    public record ReportRequest(@NotNull Long itemId, @NotBlank @Size(max = 1000) String reason) {
    }
}
