package com.example.languagelearning.dto;

import com.example.languagelearning.entity.Lesson;
import com.example.languagelearning.entity.LessonTestResult;
import com.example.languagelearning.entity.Level;
import com.example.languagelearning.entity.Word;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class LessonDtos {

    public record CreateLessonRequest(
            @NotBlank(message = "Название урока обязательно")
            String title,
            Long studentId
    ) {}

    public record AddWordRequest(
            String original,
            String translation,
            Level level
    ) {}

    public record UpdateLessonRequest(
            String title,
            String teacherComment
    ) {}

    public record LessonResponse(
            Long id,
            String title,
            String teacherComment,
            Long teacherId,
            String teacherName,
            Long studentId,
            String studentName,
            List<WordResponse> words
    ) {
        public static LessonResponse from(Lesson lesson) {
            return new LessonResponse(
                    lesson.getId(),
                    lesson.getTitle(),
                    lesson.getTeacherComment(),
                    lesson.getTeacher().getId(),
                    lesson.getTeacher().getName(),
                    lesson.getStudent().getId(),
                    lesson.getStudent().getName(),
                    lesson.getWords() == null
                            ? List.of()
                            : lesson.getWords().stream()
                            .map(WordResponse::from)
                            .toList()
            );
        }
    }

    public record WordResponse(
            Long id,
            String original,
            String translation,
            Level level
    ) {
        public static WordResponse from(Word word) {
            return new WordResponse(
                    word.getId(),
                    word.getOriginal(),
                    word.getTranslation(),
                    word.getLevel()
            );
        }
    }

    public record SubmitLessonTestRequest(
            List<AnswerRequest> answers
    ) {}

    public record AnswerRequest(
            Long wordId,
            String answer
    ) {}

    public record LessonTestResultResponse(
            Long id,
            Long lessonId,
            int total,
            int correct,
            int wrong,
            double accuracy
    ) {
        public static LessonTestResultResponse from(LessonTestResult result) {
            return new LessonTestResultResponse(
                    result.getId(),
                    result.getLesson().getId(),
                    result.getTotal(),
                    result.getCorrect(),
                    result.getWrong(),
                    result.getAccuracy()
            );
        }
    }
}