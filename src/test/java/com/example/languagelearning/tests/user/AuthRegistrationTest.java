package com.example.languagelearning.tests.user;

import com.example.languagelearning.auth.dto.RegisterResponse;
import com.example.languagelearning.tests.BaseApiTest;
import com.example.languagelearning.user.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;



import static com.example.languagelearning.utils.JsonReader.readJson;
import static com.example.languagelearning.utils.Requests.delete;
import static com.example.languagelearning.utils.Requests.post;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Проверки регистрации пользователя")
class AuthRegistrationTest extends BaseApiTest {

    private static final String REGISTER_ENDPOINT = "/api/auth/register";
    private static final String USERS_ENDPOINT = "/api/users";
    private static final String REGISTER_STUDENT_REQUEST =
            "json/auth/register/register_student_request.json";

    private User registerRequest;
    private Long createdUserId;

    @BeforeEach
    void setUp() {
        registerRequest = readJson(REGISTER_STUDENT_REQUEST, User.class);
        registerRequest.setPhone(registerRequest.getPhone() + 1);
    }

    @Test
    @DisplayName("Регистрация ученика")
    void shouldRegisterStudentSuccessfully() {
        User response = post(
                requestSpecification,
                REGISTER_ENDPOINT,
                registerRequest,
                201,
                User.class
        );

        createdUserId = response.getId();

        assertAll(
                () -> assertNotNull(createdUserId, "id пользователя не должен быть null"),
                () -> assertEquals(registerRequest.getFullName(), response.getFullName(), "ФИО не совпадает"),
                () -> assertEquals(registerRequest.getEmail(), response.getEmail(), "Email не совпадает"),
                () -> assertEquals(registerRequest.getPhone(), response.getPhone(), "Телефон не совпадает"),
                () -> assertEquals(registerRequest.getRole().name(), response.getRole().name(), "Роль не совпадает"),
                () -> assertNull(response.getPassword(), "Пароль не должен возвращаться в ответе")
        );
    }

    @AfterEach
    void tearDown() {
        if (createdUserId != null) {
            delete(requestSpecification,
                    USERS_ENDPOINT + "/" + createdUserId,
                    204
            );

            createdUserId = null;
        }
    }
}