package com.example.languagelearning.service;

import com.example.languagelearning.dto.AdminUserDtos;
import com.example.languagelearning.dto.UserResponse;
import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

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

    public List<AdminUserDtos.UserResponse> adminUsers() {
        User current = currentUser();

        if (current.getRole() != Role.ADMIN) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only ADMIN can view users");
        }

        return userRepository.findAll()
                .stream()
                .map(AdminUserDtos.UserResponse::from)
                .toList();
    }

    public AdminUserDtos.UserResponse createUserByAdmin(AdminUserDtos.CreateUserRequest request) {
        User current = currentUser();

        if (current.getRole() != Role.ADMIN) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only ADMIN can create users");
        }

        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Пользователь с таким email уже существует");
        }

        User teacher = null;

        if (request.role() == Role.STUDENT && request.teacherId() != null) {
            teacher = userRepository.findById(request.teacherId())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Teacher not found"));

            if (teacher.getRole() != Role.TEACHER) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Selected user is not TEACHER");
            }
        }

        User user = userRepository.save(
                User.builder()
                        .name(request.name())
                        .email(request.email())
                        .password(passwordEncoder.encode(request.password()))
                        .role(request.role())
                        .teacher(teacher)
                        .build()
        );

        return AdminUserDtos.UserResponse.from(user);
    }

    public AdminUserDtos.UserResponse updateUserByAdmin(Long userId, AdminUserDtos.UpdateUserRequest request) {
        User current = currentUser();

        if (current.getRole() != Role.ADMIN) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only ADMIN can update users");
        }

        User user = getUser(userId);

        userRepository.findByEmail(request.email()).ifPresent(existing -> {
            if (!existing.getId().equals(userId)) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Пользователь с таким email уже существует");
            }
        });

        User teacher = null;

        if (request.role() == Role.STUDENT && request.teacherId() != null) {
            teacher = userRepository.findById(request.teacherId())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Teacher not found"));

            if (teacher.getRole() != Role.TEACHER) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Selected user is not TEACHER");
            }
        }

        user.setName(request.name());
        user.setEmail(request.email());
        user.setRole(request.role());
        user.setTeacher(teacher);

        if (request.password() != null && !request.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }

        return AdminUserDtos.UserResponse.from(userRepository.save(user));
    }

    public void deleteUserByAdmin(Long userId) {
        User current = currentUser();

        if (current.getRole() != Role.ADMIN) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only ADMIN can delete users");
        }

        if (current.getId().equals(userId)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Нельзя удалить самого себя");
        }

        User user = getUser(userId);

        userRepository.delete(user);
    }
}
