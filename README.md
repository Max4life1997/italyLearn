# Language Learning Backend

Spring Boot backend для сайта изучения языков.

## Быстрый старт через H2

```bash
mvn spring-boot:run
```

API будет на:

```text
http://localhost:8080
```

H2 console:

```text
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:language_learning_db
User: sa
Password: пусто
```

## Запуск с PostgreSQL локально

```bash
docker compose up -d
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

## Запуск полностью через Docker

```bash
docker compose -f docker-compose.full.yml up --build
```

## Тестовые пользователи

```text
ADMIN
email: admin@test.com
password: admin123

TEACHER
email: teacher@test.com
password: teacher123

STUDENT
email: student@test.com
password: student123
```

## Основные эндпоинты

### Login

```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "student@test.com",
  "password": "student123"
}
```

В ответе будет token. Дальше передавать:

```text
Authorization: Bearer TOKEN
```

### Получить случайное задание ученику

```http
GET /api/student/tasks/random?languageId=1&level=A1
Authorization: Bearer TOKEN
```

### Отправить ответ

```http
POST /api/student/tasks/answer
Authorization: Bearer TOKEN
Content-Type: application/json

{
  "wordId": 1,
  "answer": "яблоко"
}
```

### Прогресс ученика

```http
GET /api/student/progress
Authorization: Bearer TOKEN
```

### Преподаватель смотрит учеников

```http
GET /api/teacher/students
Authorization: Bearer TOKEN
```

### Преподаватель смотрит прогресс ученика

```http
GET /api/teacher/students/3/progress
Authorization: Bearer TOKEN
```

### CRUD слов

```http
GET /api/words
POST /api/words
PUT /api/words/{id}
DELETE /api/words/{id}
```

Пример создания слова:

```json
{
  "languageId": 1,
  "original": "beautiful",
  "translation": "красивый",
  "level": "A1"
}
```
