package com.example.languagelearning.controller;

import com.example.languagelearning.dto.UserResponse;
import com.example.languagelearning.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;

    @GetMapping("/users")
    public List<UserResponse> users() {
        return userService.getAllUsers();
    }
}
