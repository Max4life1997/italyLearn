package com.example.languagelearning.config;

import com.example.languagelearning.entity.*;
import com.example.languagelearning.repository.LanguageRepository;
import com.example.languagelearning.repository.UserRepository;
import com.example.languagelearning.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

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

        Language italian = languageRepository.findByNameIgnoreCase("Italian")
                .orElseGet(() -> languageRepository.save(Language.builder().name("Italian").build()));

        if (wordRepository.count() == 0) {
            wordRepository.saveAll(List.of(
                    Word.builder().language(italian).original("ciao").translation("привет").level(Level.A1).build(),
                    Word.builder().language(italian).original("grazie").translation("спасибо").level(Level.A1).build(),
                    Word.builder().language(italian).original("per favore").translation("пожалуйста").level(Level.A1).build(),
                    Word.builder().language(italian).original("sì").translation("да").level(Level.A1).build(),
                    Word.builder().language(italian).original("no").translation("нет").level(Level.A1).build(),
                    Word.builder().language(italian).original("casa").translation("дом").level(Level.A1).build(),
                    Word.builder().language(italian).original("acqua").translation("вода").level(Level.A1).build(),
                    Word.builder().language(italian).original("pane").translation("хлеб").level(Level.A1).build(),
                    Word.builder().language(italian).original("vino").translation("вино").level(Level.A1).build(),
                    Word.builder().language(italian).original("caffè").translation("кофе").level(Level.A1).build(),
                    Word.builder().language(italian).original("latte").translation("молоко").level(Level.A1).build(),
                    Word.builder().language(italian).original("amico").translation("друг").level(Level.A1).build(),
                    Word.builder().language(italian).original("famiglia").translation("семья").level(Level.A1).build(),
                    Word.builder().language(italian).original("madre").translation("мама").level(Level.A1).build(),
                    Word.builder().language(italian).original("padre").translation("папа").level(Level.A1).build(),
                    Word.builder().language(italian).original("giorno").translation("день").level(Level.A1).build(),
                    Word.builder().language(italian).original("notte").translation("ночь").level(Level.A1).build(),
                    Word.builder().language(italian).original("buongiorno").translation("доброе утро").level(Level.A1).build(),
                    Word.builder().language(italian).original("buonasera").translation("добрый вечер").level(Level.A1).build(),
                    Word.builder().language(italian).original("arrivederci").translation("до свидания").level(Level.A1).build(),

                    Word.builder().language(italian).original("lavoro").translation("работа").level(Level.A2).build(),
                    Word.builder().language(italian).original("scuola").translation("школа").level(Level.A2).build(),
                    Word.builder().language(italian).original("viaggio").translation("путешествие").level(Level.A2).build(),
                    Word.builder().language(italian).original("biglietto").translation("билет").level(Level.A2).build(),
                    Word.builder().language(italian).original("stazione").translation("станция").level(Level.A2).build(),
                    Word.builder().language(italian).original("treno").translation("поезд").level(Level.A2).build(),
                    Word.builder().language(italian).original("macchina").translation("машина").level(Level.A2).build(),
                    Word.builder().language(italian).original("strada").translation("дорога").level(Level.A2).build(),
                    Word.builder().language(italian).original("negozio").translation("магазин").level(Level.A2).build(),
                    Word.builder().language(italian).original("prezzo").translation("цена").level(Level.A2).build(),

                    Word.builder().language(italian).original("importante").translation("важный").level(Level.B1).build(),
                    Word.builder().language(italian).original("possibile").translation("возможный").level(Level.B1).build(),
                    Word.builder().language(italian).original("difficile").translation("сложный").level(Level.B1).build(),
                    Word.builder().language(italian).original("facile").translation("лёгкий").level(Level.B1).build(),
                    Word.builder().language(italian).original("pensare").translation("думать").level(Level.B1).build(),
                    Word.builder().language(italian).original("capire").translation("понимать").level(Level.B1).build(),
                    Word.builder().language(italian).original("parlare").translation("говорить").level(Level.B1).build(),
                    Word.builder().language(italian).original("ascoltare").translation("слушать").level(Level.B1).build(),
                    Word.builder().language(italian).original("scegliere").translation("выбирать").level(Level.B1).build(),
                    Word.builder().language(italian).original("ricordare").translation("помнить").level(Level.B1).build()
            ));
        }
    }

    private void seedItalianWords(Language italian) {
        wordRepository.saveAll(List.of(
                // A1
                word("ciao", "привет", Level.A1, italian),
                word("grazie", "спасибо", Level.A1, italian),
                word("prego", "пожалуйста", Level.A1, italian),
                word("sì", "да", Level.A1, italian),
                word("no", "нет", Level.A1, italian),
                word("casa", "дом", Level.A1, italian),
                word("acqua", "вода", Level.A1, italian),
                word("pane", "хлеб", Level.A1, italian),
                word("caffè", "кофе", Level.A1, italian),
                word("latte", "молоко", Level.A1, italian),
                word("madre", "мама", Level.A1, italian),
                word("padre", "папа", Level.A1, italian),
                word("amico", "друг", Level.A1, italian),
                word("famiglia", "семья", Level.A1, italian),
                word("giorno", "день", Level.A1, italian),
                word("notte", "ночь", Level.A1, italian),
                word("buongiorno", "доброе утро", Level.A1, italian),
                word("buonasera", "добрый вечер", Level.A1, italian),
                word("arrivederci", "до свидания", Level.A1, italian),
                word("ragazzo", "мальчик", Level.A1, italian),
                word("ragazza", "девочка", Level.A1, italian),
                word("uomo", "мужчина", Level.A1, italian),
                word("donna", "женщина", Level.A1, italian),
                word("bambino", "ребёнок", Level.A1, italian),
                word("libro", "книга", Level.A1, italian),
                word("tavolo", "стол", Level.A1, italian),
                word("sedia", "стул", Level.A1, italian),
                word("porta", "дверь", Level.A1, italian),
                word("finestra", "окно", Level.A1, italian),
                word("telefono", "телефон", Level.A1, italian),

                // A2
                word("lavoro", "работа", Level.A2, italian),
                word("scuola", "школа", Level.A2, italian),
                word("viaggio", "путешествие", Level.A2, italian),
                word("biglietto", "билет", Level.A2, italian),
                word("stazione", "станция", Level.A2, italian),
                word("treno", "поезд", Level.A2, italian),
                word("macchina", "машина", Level.A2, italian),
                word("strada", "дорога", Level.A2, italian),
                word("negozio", "магазин", Level.A2, italian),
                word("prezzo", "цена", Level.A2, italian),
                word("comprare", "покупать", Level.A2, italian),
                word("vendere", "продавать", Level.A2, italian),
                word("mangiare", "есть", Level.A2, italian),
                word("bere", "пить", Level.A2, italian),
                word("dormire", "спать", Level.A2, italian),
                word("andare", "идти", Level.A2, italian),
                word("venire", "приходить", Level.A2, italian),
                word("vedere", "видеть", Level.A2, italian),
                word("sapere", "знать", Level.A2, italian),
                word("volere", "хотеть", Level.A2, italian),
                word("dovere", "должен", Level.A2, italian),
                word("potere", "мочь", Level.A2, italian),
                word("tempo", "время", Level.A2, italian),
                word("città", "город", Level.A2, italian),
                word("paese", "страна", Level.A2, italian),

                // B1
                word("importante", "важный", Level.B1, italian),
                word("possibile", "возможный", Level.B1, italian),
                word("difficile", "сложный", Level.B1, italian),
                word("facile", "лёгкий", Level.B1, italian),
                word("pensare", "думать", Level.B1, italian),
                word("capire", "понимать", Level.B1, italian),
                word("parlare", "говорить", Level.B1, italian),
                word("ascoltare", "слушать", Level.B1, italian),
                word("scegliere", "выбирать", Level.B1, italian),
                word("ricordare", "помнить", Level.B1, italian),
                word("dimenticare", "забывать", Level.B1, italian),
                word("spiegare", "объяснять", Level.B1, italian),
                word("chiedere", "спрашивать", Level.B1, italian),
                word("rispondere", "отвечать", Level.B1, italian),
                word("succedere", "случаться", Level.B1, italian),
                word("cambiare", "менять", Level.B1, italian),
                word("crescere", "расти", Level.B1, italian),
                word("migliorare", "улучшать", Level.B1, italian),
                word("problema", "проблема", Level.B1, italian),
                word("soluzione", "решение", Level.B1, italian),

                // B2
                word("opportunità", "возможность", Level.B2, italian),
                word("responsabilità", "ответственность", Level.B2, italian),
                word("esperienza", "опыт", Level.B2, italian),
                word("conoscenza", "знание", Level.B2, italian),
                word("sviluppare", "развивать", Level.B2, italian),
                word("raggiungere", "достигать", Level.B2, italian),
                word("affrontare", "сталкиваться", Level.B2, italian),
                word("superare", "преодолевать", Level.B2, italian),
                word("confrontare", "сравнивать", Level.B2, italian),
                word("dimostrare", "доказывать", Level.B2, italian),
                word("mantenere", "поддерживать", Level.B2, italian),
                word("evitare", "избегать", Level.B2, italian),
                word("permettere", "позволять", Level.B2, italian),
                word("rappresentare", "представлять", Level.B2, italian),
                word("comportamento", "поведение", Level.B2, italian),

                // C1
                word("consapevolezza", "осознанность", Level.C1, italian),
                word("approfondire", "углублять", Level.C1, italian),
                word("sottolineare", "подчёркивать", Level.C1, italian),
                word("influenzare", "влиять", Level.C1, italian),
                word("coinvolgere", "вовлекать", Level.C1, italian),
                word("trascurare", "пренебрегать", Level.C1, italian),
                word("contraddire", "противоречить", Level.C1, italian),
                word("presupporre", "предполагать", Level.C1, italian),
                word("conseguenza", "последствие", Level.C1, italian),
                word("atteggiamento", "отношение", Level.C1, italian)
        ));
    }

    private Word word(String original, String translation, Level level, Language language) {
        return Word.builder()
                .language(language)
                .original(original)
                .translation(translation)
                .level(level)
                .build();
    }
}