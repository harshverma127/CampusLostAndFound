package com.harsh.campuslostfound.dto;

import java.time.Instant;

public class ActivityDtos {

    public record ActivityResponse(
            Long id,
            String userName,
            String action,
            String details,
            Instant createdAt
    ) {
    }
}