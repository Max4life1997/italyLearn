package com.example.languagelearning.service;

import com.example.languagelearning.dto.LessonDtos;
import com.example.languagelearning.entity.Language;
import com.example.languagelearning.entity.Lesson;
import com.example.languagelearning.entity.LessonTestResult;
import com.example.languagelearning.entity.Role;
import com.example.languagelearning.entity.User;
import com.example.languagelearning.entity.Word;
import com.example.languagelearning.exception.ApiException;
import com.example.languagelearning.repository.LanguageRepository;
import com.example.languagelearning.repository.LessonRepository;
import com.example.languagelearning.repository.LessonTestResultRepository;
import com.example.languagelearning.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;
    private final LanguageRepository languageRepository;
    private final LessonTestResultRepository lessonTestResultRepository;
    private final WordRepository wordRepository;
    private final UserService userService;

    public List<LessonDtos.LessonResponse> teacherLessons() {
        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only TEACHER can view lessons");
        }

        return lessonRepository.findByTeacherId(teacher.getId())
                .stream()
                .map(LessonDtos.LessonResponse::from)
                .toList();
    }

    public LessonDtos.LessonResponse createLesson(LessonDtos.CreateLessonRequest request) {
        User teacher = userService.currentUser();

        if (lessonRepository.existsByTitleIgnoreCaseAndStudentId(
                request.title(),
                request.studentId()
        )) {
            throw new ApiException(
                    HttpStatus.BAD_REQUEST,
                    "У ученика уже есть урок с таким названием"
            );
        }

        if (teacher.getRole() != Role.TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only TEACHER can create lessons");
        }

        User student = userService.getUser(request.studentId());

        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "User is not STUDENT");
        }

        Lesson lesson = lessonRepository.save(
                Lesson.builder()
                        .title(request.title())
                        .teacher(teacher)
                        .student(student)
                        .words(new ArrayList<>())
                        .build()
        );

        return LessonDtos.LessonResponse.from(lesson);
    }

    public LessonDtos.LessonResponse addWordToLesson(Long lessonId, LessonDtos.AddWordRequest request) {
        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only TEACHER can add words to lessons");
        }

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        if (!lesson.getTeacher().getId().equals(teacher.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only lesson teacher can add words");
        }

        Language italian = languageRepository.findByNameIgnoreCase("Italian")
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Italian language not found"));

        Word word = wordRepository.save(
                Word.builder()
                        .language(italian)
                        .original(request.original())
                        .translation(request.translation())
                        .level(request.level())
                        .build()
        );

        lesson.getWords().add(word);

        Lesson savedLesson = lessonRepository.save(lesson);

        return LessonDtos.LessonResponse.from(savedLesson);
    }

    public List<LessonDtos.LessonResponse> studentLessons() {
        User student = userService.currentUser();

        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only STUDENT can view lessons");
        }

        return lessonRepository.findByStudentId(student.getId())
                .stream()
                .map(LessonDtos.LessonResponse::from)
                .toList();
    }

    public LessonDtos.LessonTestResultResponse submitLessonTest(
            Long lessonId,
            LessonDtos.SubmitLessonTestRequest request
    ) {
        User student = userService.currentUser();

        if (student.getRole() != Role.STUDENT) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only STUDENT can pass lesson test");
        }

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        if (!lesson.getStudent().getId().equals(student.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "This lesson is not assigned to current student");
        }

        int total = request.answers().size();
        int correct = 0;

        for (LessonDtos.AnswerRequest answer : request.answers()) {
            Word word = lesson.getWords()
                    .stream()
                    .filter(w -> w.getId().equals(answer.wordId()))
                    .findFirst()
                    .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Word is not in this lesson"));

            if (isAnswerCorrect(answer.answer(), word.getTranslation())) {
                correct++;
            }
        }

        int wrong = total - correct;
        double accuracy = total == 0
                ? 0
                : Math.round(((double) correct / total) * 10000.0) / 100.0;

        LessonTestResult result = lessonTestResultRepository.save(
                LessonTestResult.builder()
                        .lesson(lesson)
                        .student(student)
                        .total(total)
                        .correct(correct)
                        .wrong(wrong)
                        .accuracy(accuracy)
                        .build()
        );

        return LessonDtos.LessonTestResultResponse.from(result);
    }

    public void deleteLesson(Long lessonId) {
        User currentUser = userService.currentUser();

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        boolean isLessonTeacher =
                currentUser.getRole() == Role.TEACHER
                        && lesson.getTeacher().getId().equals(currentUser.getId());

        if (!isAdmin && !isLessonTeacher) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only ADMIN or lesson TEACHER can delete lesson");
        }

        lessonRepository.delete(lesson);
    }

    public LessonDtos.LessonResponse updateLesson(
            Long lessonId,
            LessonDtos.UpdateLessonRequest request
    ) {
        User currentUser = userService.currentUser();

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        boolean isLessonTeacher =
                currentUser.getRole() == Role.TEACHER
                        && lesson.getTeacher().getId().equals(currentUser.getId());

        if (!isAdmin && !isLessonTeacher) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only ADMIN or lesson TEACHER can update lesson");
        }

        String title = request.title() == null ? "" : request.title().trim();

        if (title.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Название урока обязательно");
        }

        if (!lesson.getTitle().equalsIgnoreCase(title)
                && lessonRepository.existsByTitleIgnoreCaseAndStudentId(title, lesson.getStudent().getId())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "У ученика уже есть урок с таким названием");
        }

        lesson.setTitle(title);
        lesson.setTeacherComment(request.teacherComment());

        return LessonDtos.LessonResponse.from(lessonRepository.save(lesson));
    }

    public LessonDtos.LessonResponse removeWordFromLesson(Long lessonId, Long wordId) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER ||
                !lesson.getTeacher().getId().equals(teacher.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only lesson teacher can remove words");
        }

        lesson.getWords().removeIf(word -> word.getId().equals(wordId));

        return LessonDtos.LessonResponse.from(lessonRepository.save(lesson));
    }

    public LessonDtos.LessonResponse updateWordInLesson(
            Long lessonId,
            Long wordId,
            LessonDtos.AddWordRequest request
    ) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lesson not found"));

        User teacher = userService.currentUser();

        if (teacher.getRole() != Role.TEACHER ||
                !lesson.getTeacher().getId().equals(teacher.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only lesson teacher can update words");
        }

        Word word = lesson.getWords()
                .stream()
                .filter(w -> w.getId().equals(wordId))
                .findFirst()
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Word not found in lesson"));

        if (request.original() == null || request.original().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Введите слово");
        }

        if (request.translation() == null || request.translation().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Введите перевод");
        }

        word.setOriginal(request.original().trim());
        word.setTranslation(request.translation().trim());
        word.setLevel(request.level());

        wordRepository.save(word);

        return LessonDtos.LessonResponse.from(lessonRepository.save(lesson));
    }

    private boolean isAnswerCorrect(String userAnswer, String correctAnswer) {
        String user = normalize(userAnswer);
        String correct = normalize(correctAnswer);

        if (user.equals(correct)) {
            return true;
        }

        int distance = levenshteinDistance(user, correct);

        if (correct.length() <= 4) {
            return distance <= 1;
        }

        if (correct.length() <= 8) {
            return distance <= 2;
        }

        return distance <= 3;
    }

    private String normalize(String value) {
        return value == null
                ? ""
                : value.trim()
                .toLowerCase()
                .replace("ё", "е")
                .replaceAll("\\s+", " ");
    }

    private int levenshteinDistance(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];

        for (int i = 0; i <= a.length(); i++) {
            dp[i][0] = i;
        }

        for (int j = 0; j <= b.length(); j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;

                dp[i][j] = Math.min(
                        Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + cost
                );
            }
        }

        return dp[a.length()][b.length()];
    }
}