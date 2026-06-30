package com.home.security.alert.system.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.home.security.alert.system.dto.JwtResponse;
import com.home.security.alert.system.dto.LoginRequest;
import com.home.security.alert.system.dto.RegisterRequest;
import com.home.security.alert.system.entity.User;

public interface UserService extends UserDetailsService {

    // Register new user
    User registerUser(RegisterRequest request);

    // Login validation
    JwtResponse login(LoginRequest request);

    // Find user by email
    Optional<User> findByEmail(String email);

    // Find user by id
    Optional<User> findById(UUID id);

    // Update profile
    User updateProfile(UUID id, RegisterRequest request);

    // Delete user
    void deleteUser(UUID id);

    // Check email exists
    boolean existsByEmail(String email);
}