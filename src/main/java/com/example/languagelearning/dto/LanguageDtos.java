package com.example.languagelearning.dto;

import com.example.languagelearning.entity.Language;
import jakarta.validation.constraints.NotBlank;

public class LanguageDtos {
    public record LanguageRequest(@NotBlank String name) {}
    public record LanguageResponse(Long id, String name) {
        public static LanguageResponse from(Language language) {
            return new LanguageResponse(language.getId(), language.getName());
        }
    }
}
