package com.example.languagelearning.dto;

import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;

public class AdminUserDtos {

    public record CreateUserRequest(
            String name,
            String email,
            String password,
            Role role,
            Long teacherId
    ) {}

    public record UpdateUserRequest(
            String name,
            String email,
            String password,
            Role role,
            Long teacherId
    ) {}

    public record UserResponse(
            Long id,
            String name,
            String email,
            Role role,
            Long teacherId,
            String teacherName
    ) {
        public static UserResponse from(User user) {
            return new UserResponse(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole(),
                    user.getTeacher() == null ? null : user.getTeacher().getId(),
                    user.getTeacher() == null ? null : user.getTeacher().getName()
            );
        }
    }
}