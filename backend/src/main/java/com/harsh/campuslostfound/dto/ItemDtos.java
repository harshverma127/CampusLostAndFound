package com.harsh.campuslostfound.dto;

import com.harsh.campuslostfound.entity.ItemStatus;
import com.harsh.campuslostfound.entity.ItemType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class ItemDtos {
    private ItemDtos() {
    }

    public record ItemRequest(
            @NotBlank @Size(max = 140) String title,
            @NotBlank @Size(max = 1200) String description,
            @NotNull ItemType type,
            @NotNull Long categoryId,
            @Size(max = 80) String brand,
            @Size(max = 60) String color,
            @NotBlank @Size(max = 140) String location,
            @NotNull LocalDate incidentDate,
            @PositiveOrZero BigDecimal reward,
            List<String> imageUrls
    ) {
    }

    public record ItemResponse(
            Long id,
            String title,
            String description,
            ItemType type,
            ItemStatus status,
            Long categoryId,
            String category,
            String brand,
            String color,
            String location,
            LocalDate incidentDate,
            BigDecimal reward,
            String ownerName,
            Long ownerId,
            List<String> imageUrls,
            Instant createdAt
    ) {
    }

    public record MatchResponse(Long itemId, String title, String category, String brand, String color, String location, int score, String label) {
    }
}
