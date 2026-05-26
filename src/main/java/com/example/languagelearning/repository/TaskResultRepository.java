package com.example.languagelearning.repository;

import com.example.languagelearning.entity.TaskResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskResultRepository extends JpaRepository<TaskResult, Long> {
    List<TaskResult> findByStudentIdOrderByCreatedAtDesc(Long studentId);
    long countByStudentId(Long studentId);
    long countByStudentIdAndCorrectTrue(Long studentId);
}
