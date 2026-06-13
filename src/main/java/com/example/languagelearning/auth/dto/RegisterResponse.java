package com.example.languagelearning.auth.dto;

import com.example.languagelearning.user.Role;

public record RegisterResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        Role role
) {
}