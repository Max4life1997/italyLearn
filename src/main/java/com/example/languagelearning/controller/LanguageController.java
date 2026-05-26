package com.example.languagelearning.controller;

import com.example.languagelearning.dto.LanguageDtos;
import com.example.languagelearning.service.LanguageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/languages")
@RequiredArgsConstructor
public class LanguageController {
    private final LanguageService languageService;

    @GetMapping
    public List<LanguageDtos.LanguageResponse> getAll() {
        return languageService.getAll();
    }

    @PostMapping
    public LanguageDtos.LanguageResponse create(@Valid @RequestBody LanguageDtos.LanguageRequest request) {
        return languageService.create(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        languageService.delete(id);
    }
}
