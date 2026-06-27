package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.AuthDtos.UserResponse;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.ResourceNotFoundException;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse me() {
        return toResponse(currentUser());
    }

    public UserResponse updateProfile(UserResponse request) {
        User user = currentUser();
        user.setName(request.name());
        user.setPhone(request.phone());
        user.setDepartment(request.department());
        user.setProfilePhotoUrl(request.profilePhotoUrl());
        return toResponse(userRepository.save(user));
    }

    public List<UserResponse> allUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));
        userRepository.delete(user);
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow(() -> new ResourceNotFoundException("User not found."));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getPhone(), user.getDepartment(), user.getProfilePhotoUrl(), user.getRole());
    }
}
