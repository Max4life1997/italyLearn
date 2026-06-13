package com.example.languagelearning.repository;

import com.example.languagelearning.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByTeacherId(Long teacherId);
    List<Lesson> findByStudentId(Long studentId);

    boolean existsByTitleIgnoreCaseAndStudentId(
            String title,
            Long studentId
    );
}