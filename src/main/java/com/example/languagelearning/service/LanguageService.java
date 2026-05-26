package com.example.languagelearning.service;

import com.example.languagelearning.dto.LanguageDtos;
import com.example.languagelearning.entity.Language;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LanguageService {
    private final LanguageRepository languageRepository;

    public Language get(Long id) {
        return languageRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Language not found"));
    }

    public List<LanguageDtos.LanguageResponse> getAll() {
        return languageRepository.findAll().stream().map(LanguageDtos.LanguageResponse::from).toList();
    }

    public LanguageDtos.LanguageResponse create(LanguageDtos.LanguageRequest request) {
        languageRepository.findByNameIgnoreCase(request.name()).ifPresent(l -> {
            throw new ApiException(HttpStatus.CONFLICT, "Language already exists");
        });
        Language saved = languageRepository.save(Language.builder().name(request.name()).build());
        return LanguageDtos.LanguageResponse.from(saved);
    }

    public void delete(Long id) {
        languageRepository.delete(get(id));
    }
}
