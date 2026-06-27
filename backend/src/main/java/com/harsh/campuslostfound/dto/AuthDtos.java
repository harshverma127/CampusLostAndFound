package com.harsh.campuslostfound.dto;

import com.harsh.campuslostfound.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class AuthDtos {
    private AuthDtos() {
    }

    public record SignupRequest(
            @NotBlank @Size(max = 100) String name,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 6, max = 80) String password,
            @NotBlank @Size(max = 30) String phone,
            @NotBlank @Size(max = 120) String department
    ) {
    }

    public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {
    }

    public record AuthResponse(String token, UserResponse user) {
    }

    public record UserResponse(Long id, String name, String email, String phone, String department, String profilePhotoUrl, Role role) {
    }
}
