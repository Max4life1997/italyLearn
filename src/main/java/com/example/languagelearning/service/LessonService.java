package com.example.languagelearning.service;

import com.example.languagelearning.dto.LessonDtos;
import com.example.languagelearning.entity.Language;
import com.example.languagelearning.entity.Lesson;
import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.entity.Word;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.LanguageRepository;
import com.example.languagelearning.repository.LessonRepository;
import com.example.languagelearning.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;
    private final LanguageRepository languageRepository;
    private final WordRepository wordRepository;
    private final UserService userService;

    public List<LessonDtos.LessonResponse> teacherLessons() {
        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only TEACHER can view lessons");
        }

        return lessonRepository.findByTeacherId(teacher.getId())
                .stream()
                .map(LessonDtos.LessonResponse::from)
                .toList();
    }

    public LessonDtos.LessonResponse createLesson(LessonDtos.CreateLessonRequest request) {
        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only TEACHER can create lessons");
        }

        User student = userService.getUser(request.studentId());

        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "User is not STUDENT");
        }

        Lesson lesson = lessonRepository.save(
                Lesson.builder()
                        .title(request.title())
                        .teacher(teacher)
                        .student(student)
                        .words(new ArrayList<>())
                        .build()
        );

        return LessonDtos.LessonResponse.from(lesson);
    }

    public LessonDtos.LessonResponse addWordToLesson(Long lessonId, LessonDtos.AddWordRequest request) {
        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only TEACHER can add words to lessons");
        }

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        if (!lesson.getTeacher().getId().equals(teacher.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only lesson teacher can add words");
        }

        Language italian = languageRepository.findByNameIgnoreCase("Italian")
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Italian language not found"));

        Word word = wordRepository.save(
                Word.builder()
                        .language(italian)
                        .original(request.original())
                        .translation(request.translation())
                        .level(request.level())
                        .build()
        );

        lesson.getWords().add(word);

        Lesson savedLesson = lessonRepository.save(lesson);

        return LessonDtos.LessonResponse.from(savedLesson);
    }

    public List<LessonDtos.LessonResponse> studentLessons() {
        User student = userService.currentUser();

        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only STUDENT can view lessons");
        }

        return lessonRepository.findByStudentId(student.getId())
                .stream()
                .map(LessonDtos.LessonResponse::from)
                .toList();
    }
}