package com.example.languagelearning.auth;

import com.example.languagelearning.auth.dto.RegisterRequest;
import com.example.languagelearning.auth.dto.RegisterResponse;
import com.example.languagelearning.exception.DuplicateResourceException;
import com.example.languagelearning.user.User;
import com.example.languagelearning.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Пользователь с таким email уже существует");
        }

        if (userRepository.existsByPhone(request.phone())) {
            throw new DuplicateResourceException("Пользователь с таким телефоном уже существует");
        }

        User user = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phone(request.phone())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .build();

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getRole()
        );
    }
}