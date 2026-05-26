package com.example.languagelearning.service;

import com.example.languagelearning.dto.UserResponse;
import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User currentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Current user not found"));
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    public List<UserResponse> getStudentsForTeacher() {
        User teacher = currentUser();
        if (teacher.getRole() == Role.ADMIN) {
            return userRepository.findByRole(Role.STUDENT).stream().map(UserResponse::from).toList();
        }
        return userRepository.findByTeacherIdAndRole(teacher.getId(), Role.STUDENT).stream().map(UserResponse::from).toList();
    }
}
