package com.example.languagelearning.service;

import com.example.languagelearning.dto.TaskDtos;
import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.TaskResult;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.entity.Word;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.TaskResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskResultRepository taskResultRepository;
    private final WordService wordService;
    private final UserService userService;

    public TaskDtos.AnswerResponse answer(TaskDtos.AnswerRequest request) {
        User student = userService.currentUser();
        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only STUDENT can submit answers");
        }
        Word word = wordService.get(request.wordId());
        boolean correct = normalize(word.getTranslation()).equals(normalize(request.answer()));
        TaskResult result = taskResultRepository.save(TaskResult.builder()
                .student(student)
                .word(word)
                .userAnswer(request.answer())
                .correct(correct)
                .build());
        return new TaskDtos.AnswerResponse(result.getId(), correct, word.getTranslation(), request.answer());
    }

    public TaskDtos.ProgressResponse progress(Long studentId) {
        User current = userService.currentUser();
        User student = userService.getUser(studentId);
        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "User is not STUDENT");
        }
        if (current.getRole() == Role.STUDENT && !current.getId().equals(studentId)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Student can view only own progress");
        }
        if (current.getRole() == Role.TEACHER && (student.getTeacher() == null || !student.getTeacher().getId().equals(current.getId()))) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Teacher can view only assigned students");
        }

        List<TaskResult> results = taskResultRepository.findByStudentIdOrderByCreatedAtDesc(studentId);
        long total = taskResultRepository.countByStudentId(studentId);
        long correct = taskResultRepository.countByStudentIdAndCorrectTrue(studentId);
        long wrong = total - correct;
        double accuracy = total == 0 ? 0 : Math.round(((double) correct / total) * 10000.0) / 100.0;
        return new TaskDtos.ProgressResponse(
                student.getId(),
                student.getName(),
                total,
                correct,
                wrong,
                accuracy,
                results.stream().limit(20).map(TaskDtos.ResultResponse::from).toList()
        );
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase().replaceAll("\\s+", " ");
    }
}
