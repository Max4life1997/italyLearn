package com.example.languagelearning.service;

import com.example.languagelearning.dto.AuthDtos;
import com.example.languagelearning.dto.UserResponse;
import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.UserRepository;
import com.example.languagelearning.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already exists");
        }

        User teacher = null;
        if (request.role() == Role.STUDENT && request.teacherId() != null) {
            teacher = userRepository.findById(request.teacherId())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Teacher not found"));
            if (teacher.getRole() != Role.TEACHER) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "teacherId must belong to TEACHER user");
            }
        }

        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .teacher(teacher)
                .build();
        userRepository.save(user);

        String token = jwtService.generateToken(user, Map.of("role", user.getRole().name(), "userId", user.getId()));
        return new AuthDtos.AuthResponse(token, UserResponse.from(user));
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        String token = jwtService.generateToken(user, Map.of("role", user.getRole().name(), "userId", user.getId()));
        return new AuthDtos.AuthResponse(token, UserResponse.from(user));
    }
}
