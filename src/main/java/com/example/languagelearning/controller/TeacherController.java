package com.example.languagelearning.controller;

import com.example.languagelearning.dto.TaskDtos;
import com.example.languagelearning.dto.UserResponse;
import com.example.languagelearning.service.TaskService;
import com.example.languagelearning.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final UserService userService;
    private final TaskService taskService;

    @GetMapping("/students")
    public List<UserResponse> students() {
        return userService.getStudentsForTeacher();
    }

    @GetMapping("/students/{studentId}/progress")
    public TaskDtos.ProgressResponse studentProgress(@PathVariable Long studentId) {
        return taskService.progress(studentId);
    }
}
