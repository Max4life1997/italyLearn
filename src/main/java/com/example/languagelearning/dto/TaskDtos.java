package com.example.languagelearning.dto;

import com.example.languagelearning.entity.Level;
import com.example.languagelearning.entity.TaskResult;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public class TaskDtos {
    public record AnswerRequest(
            @NotNull Long wordId,
            @NotBlank String answer
    ) {}

    public record AnswerResponse(
            Long resultId,
            boolean correct,
            String correctTranslation,
            String userAnswer
    ) {}

    public record ResultResponse(
            Long id,
            Long wordId,
            String original,
            String correctTranslation,
            String userAnswer,
            boolean correct,
            Level level,
            LocalDateTime createdAt
    ) {
        public static ResultResponse from(TaskResult result) {
            return new ResultResponse(
                    result.getId(),
                    result.getWord().getId(),
                    result.getWord().getOriginal(),
                    result.getWord().getTranslation(),
                    result.getUserAnswer(),
                    result.isCorrect(),
                    result.getWord().getLevel(),
                    result.getCreatedAt()
            );
        }
    }

    public record ProgressResponse(
            Long studentId,
            String studentName,
            long totalAnswers,
            long correctAnswers,
            long wrongAnswers,
            double accuracyPercent,
            List<ResultResponse> lastResults
    ) {}
}
