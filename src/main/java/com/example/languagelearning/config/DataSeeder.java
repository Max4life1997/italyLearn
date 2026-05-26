package com.example.languagelearning.config;

import com.example.languagelearning.entity.*;
import com.example.languagelearning.repository.LanguageRepository;
import com.example.languagelearning.repository.UserRepository;
import com.example.languagelearning.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final LanguageRepository languageRepository;
    private final WordRepository wordRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        User admin = userRepository.findByEmail("admin@test.com").orElseGet(() -> userRepository.save(User.builder()
                .name("Admin")
                .email("admin@test.com")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN)
                .build()));

        User teacher = userRepository.findByEmail("teacher@test.com").orElseGet(() -> userRepository.save(User.builder()
                .name("Teacher")
                .email("teacher@test.com")
                .password(passwordEncoder.encode("teacher123"))
                .role(Role.TEACHER)
                .build()));

        userRepository.findByEmail("student@test.com").orElseGet(() -> userRepository.save(User.builder()
                .name("Student")
                .email("student@test.com")
                .password(passwordEncoder.encode("student123"))
                .role(Role.STUDENT)
                .teacher(teacher)
                .build()));

        Language english = languageRepository.findByNameIgnoreCase("English")
                .orElseGet(() -> languageRepository.save(Language.builder().name("English").build()));

        if (wordRepository.count() == 0) {
            wordRepository.save(Word.builder().language(english).original("apple").translation("яблоко").level(Level.A1).build());
            wordRepository.save(Word.builder().language(english).original("cat").translation("кот").level(Level.A1).build());
            wordRepository.save(Word.builder().language(english).original("house").translation("дом").level(Level.A1).build());
            wordRepository.save(Word.builder().language(english).original("expect").translation("ожидать").level(Level.A2).build());
            wordRepository.save(Word.builder().language(english).original("impressive").translation("впечатляющий").level(Level.B1).build());
        }
    }
}
