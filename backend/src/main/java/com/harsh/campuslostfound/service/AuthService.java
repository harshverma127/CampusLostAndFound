package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.AuthDtos.AuthResponse;
import com.harsh.campuslostfound.dto.AuthDtos.LoginRequest;
import com.harsh.campuslostfound.dto.AuthDtos.SignupRequest;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.BadRequestException;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import com.harsh.campuslostfound.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ActivityService activityService;

    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email is already registered.");
        }
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setPhone(request.phone());
        user.setDepartment(request.department());
        User saved = userRepository.save(user);
        activityService.log(saved, "SIGNUP", "Account created.");
        String token = jwtService.generateToken(new CustomUserDetails(saved));
        return new AuthResponse(token, toUserResponse(saved));
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user = userRepository.findByEmail(request.email()).orElseThrow();
        activityService.log(user, "LOGIN", "User logged in.");
        String token = jwtService.generateToken(new CustomUserDetails(user));
        return new AuthResponse(token, toUserResponse(user));
    }

    private com.harsh.campuslostfound.dto.AuthDtos.UserResponse toUserResponse(User user) {
        return new com.harsh.campuslostfound.dto.AuthDtos.UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getDepartment(),
                user.getProfilePhotoUrl(),
                user.getRole()
        );
    }
}
