package com.example.languagelearning.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public class JsonReader {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T readJson(String path, Class<T> clazz) {
        try (var inputStream = JsonReader.class.getClassLoader().getResourceAsStream(path)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("JSON файл не найден: " + path);
            }

            return objectMapper.readValue(inputStream, clazz);
        } catch (IOException exception) {
            throw new RuntimeException("Ошибка чтения JSON файла: " + path, exception);
        }
    }
}