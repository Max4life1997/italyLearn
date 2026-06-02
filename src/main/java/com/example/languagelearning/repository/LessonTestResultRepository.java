package com.example.languagelearning.repository;

import com.example.languagelearning.entity.LessonTestResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonTestResultRepository extends JpaRepository<LessonTestResult, Long> {
    List<LessonTestResult> findByLessonIdOrderByCreatedAtDesc(Long lessonId);
}