package com.example.languagelearning.controller;

import com.example.languagelearning.dto.AdminUserDtos;
import com.example.languagelearning.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public List<AdminUserDtos.UserResponse> users() {
        return userService.adminUsers();
    }

    @PostMapping
    public AdminUserDtos.UserResponse createUser(
            @RequestBody AdminUserDtos.CreateUserRequest request
    ) {
        return userService.createUserByAdmin(request);
    }

    @PutMapping("/{userId}")
    public AdminUserDtos.UserResponse updateUser(
            @PathVariable Long userId,
            @RequestBody AdminUserDtos.UpdateUserRequest request
    ) {
        return userService.updateUserByAdmin(userId, request);
    }

    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable Long userId) {
        userService.deleteUserByAdmin(userId);
    }
}