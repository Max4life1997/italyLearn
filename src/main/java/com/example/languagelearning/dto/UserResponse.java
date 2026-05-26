package com.example.languagelearning.dto;

import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;

public record UserResponse(Long id, String name, String email, Role role, Long teacherId) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getTeacher() == null ? null : user.getTeacher().getId()
        );
    }
}
