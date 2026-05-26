package com.example.languagelearning.repository;

import com.example.languagelearning.entity.Level;
import com.example.languagelearning.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WordRepository extends JpaRepository<Word, Long> {
    List<Word> findByLanguageIdAndLevel(Long languageId, Level level);
}
