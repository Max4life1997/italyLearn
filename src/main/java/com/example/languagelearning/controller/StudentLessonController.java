package com.example.languagelearning.controller;

import com.example.languagelearning.dto.LessonDtos;
import com.example.languagelearning.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/student/lessons")
@RequiredArgsConstructor
public class StudentLessonController {

    private final LessonService lessonService;

    @GetMapping
    public List<LessonDtos.LessonResponse> lessons() {
        return lessonService.studentLessons();
    }
}
