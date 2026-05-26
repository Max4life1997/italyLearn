package com.example.languagelearning.dto;

import com.example.languagelearning.entity.Level;
import com.example.languagelearning.entity.Word;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class WordDtos {
    public record WordRequest(
            @NotNull Long languageId,
            @NotBlank String original,
            @NotBlank String translation,
            @NotNull Level level
    ) {}

    public record WordResponse(Long id, Long languageId, String languageName, String original, String translation, Level level) {
        public static WordResponse from(Word word) {
            return new WordResponse(
                    word.getId(),
                    word.getLanguage().getId(),
                    word.getLanguage().getName(),
                    word.getOriginal(),
                    word.getTranslation(),
                    word.getLevel()
            );
        }
    }

    public record TaskWordResponse(Long wordId, String original, Level level, String languageName) {
        public static TaskWordResponse from(Word word) {
            return new TaskWordResponse(word.getId(), word.getOriginal(), word.getLevel(), word.getLanguage().getName());
        }
    }
}
