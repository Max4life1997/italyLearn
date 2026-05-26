package com.example.languagelearning.service;

import com.example.languagelearning.dto.WordDtos;
import com.example.languagelearning.entity.Level;
import com.example.languagelearning.entity.Word;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class WordService {
    private final WordRepository wordRepository;
    private final LanguageService languageService;
    private final Random random = new Random();

    public Word get(Long id) {
        return wordRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Word not found"));
    }

    public List<WordDtos.WordResponse> getAll() {
        return wordRepository.findAll().stream().map(WordDtos.WordResponse::from).toList();
    }

    public WordDtos.WordResponse create(WordDtos.WordRequest request) {
        Word word = Word.builder()
                .language(languageService.get(request.languageId()))
                .original(request.original())
                .translation(request.translation())
                .level(request.level())
                .build();
        return WordDtos.WordResponse.from(wordRepository.save(word));
    }

    public WordDtos.WordResponse update(Long id, WordDtos.WordRequest request) {
        Word word = get(id);
        word.setLanguage(languageService.get(request.languageId()));
        word.setOriginal(request.original());
        word.setTranslation(request.translation());
        word.setLevel(request.level());
        return WordDtos.WordResponse.from(wordRepository.save(word));
    }

    public void delete(Long id) {
        wordRepository.delete(get(id));
    }

    public WordDtos.TaskWordResponse randomTask(Long languageId, Level level) {
        List<Word> words = wordRepository.findByLanguageIdAndLevel(languageId, level);
        if (words.isEmpty()) {
            throw new ApiException(HttpStatus.NOT_FOUND, "No words found for this language and level");
        }
        return WordDtos.TaskWordResponse.from(words.get(random.nextInt(words.size())));
    }
}
