package com.example.languagelearning.controller;

import com.example.languagelearning.dto.LessonDtos;
import com.example.languagelearning.service.LessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/teacher/lessons")
@RequiredArgsConstructor
public class TeacherLessonController {

    private final LessonService lessonService;

    @GetMapping
    public List<LessonDtos.LessonResponse> lessons() {
        return lessonService.teacherLessons();
    }

    @PostMapping
    public LessonDtos.LessonResponse createLesson(
            @Valid @RequestBody LessonDtos.CreateLessonRequest request
    ) {
        return lessonService.createLesson(request);
    }

    @PostMapping("/{lessonId}/words")
    public LessonDtos.LessonResponse addWord(
            @PathVariable Long lessonId,
            @RequestBody LessonDtos.AddWordRequest request
    ) {
        return lessonService.addWordToLesson(lessonId, request);
    }

    @DeleteMapping("/{lessonId}")
    public void deleteLesson(@PathVariable Long lessonId) {
        lessonService.deleteLesson(lessonId);
    }

    @PutMapping("/{lessonId}")
    public LessonDtos.LessonResponse updateLesson(
            @PathVariable Long lessonId,
            @RequestBody LessonDtos.UpdateLessonRequest request
    ) {
        return lessonService.updateLesson(lessonId, request);
    }

    @DeleteMapping("/{lessonId}/words/{wordId}")
    public LessonDtos.LessonResponse removeWordFromLesson(
            @PathVariable Long lessonId,
            @PathVariable Long wordId
    ) {
        return lessonService.removeWordFromLesson(lessonId, wordId);
    }

    @PutMapping("/{lessonId}/words/{wordId}")
    public LessonDtos.LessonResponse updateWordInLesson(
            @PathVariable Long lessonId,
            @PathVariable Long wordId,
            @RequestBody LessonDtos.AddWordRequest request
    ) {
        return lessonService.updateWordInLesson(lessonId, wordId, request);
    }
}