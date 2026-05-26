package com.example.languagelearning.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "words")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "language_id")
    private Language language;

    @Column(nullable = false)
    private String original;

    @Column(nullable = false)
    private String translation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Level level;
}
