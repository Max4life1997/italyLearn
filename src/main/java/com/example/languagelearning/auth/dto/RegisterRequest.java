package com.example.languagelearning.auth.dto;

import com.example.languagelearning.user.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "ФИО обязательно")
        String fullName,

        @Email(message = "Некорректный email")
        @NotBlank(message = "Email обязателен")
        String email,

        @NotBlank(message = "Телефон обязателен")
        String phone,

        @Size(min = 6, message = "Пароль должен быть минимум 6 символов")
        @NotBlank(message = "Пароль обязателен")
        String password,

        @NotNull(message = "Роль обязательна")
        Role role
) {
}