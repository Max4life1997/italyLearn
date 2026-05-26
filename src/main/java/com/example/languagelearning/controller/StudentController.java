package com.example.languagelearning.controller;

import com.example.languagelearning.dto.TaskDtos;
import com.example.languagelearning.dto.WordDtos;
import com.example.languagelearning.entity.Level;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.service.TaskService;
import com.example.languagelearning.service.UserService;
import com.example.languagelearning.service.WordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {
    private final WordService wordService;
    private final TaskService taskService;
    private final UserService userService;

    @GetMapping("/tasks/random")
    public WordDtos.TaskWordResponse randomTask(@RequestParam Long languageId, @RequestParam Level level) {
        return wordService.randomTask(languageId, level);
    }

    @PostMapping("/tasks/answer")
    public TaskDtos.AnswerResponse answer(@Valid @RequestBody TaskDtos.AnswerRequest request) {
        return taskService.answer(request);
    }

    @GetMapping("/progress")
    public TaskDtos.ProgressResponse myProgress() {
        User current = userService.currentUser();
        return taskService.progress(current.getId());
    }
}
