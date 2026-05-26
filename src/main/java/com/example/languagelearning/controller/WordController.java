package com.example.languagelearning.controller;

import com.example.languagelearning.dto.WordDtos;
import com.example.languagelearning.service.WordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordController {
    private final WordService wordService;

    @GetMapping
    public List<WordDtos.WordResponse> getAll() {
        return wordService.getAll();
    }

    @PostMapping
    public WordDtos.WordResponse create(@Valid @RequestBody WordDtos.WordRequest request) {
        return wordService.create(request);
    }

    @PutMapping("/{id}")
    public WordDtos.WordResponse update(@PathVariable Long id, @Valid @RequestBody WordDtos.WordRequest request) {
        return wordService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        wordService.delete(id);
    }
}
