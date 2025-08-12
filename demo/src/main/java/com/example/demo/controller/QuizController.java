package com.example.demo.controller;

import com.example.demo.Entity.Question;
import com.example.demo.Entity.Quiz;
import com.example.demo.dto.QuizSubmission;
import com.example.demo.dto.UserAnswer;
import com.example.demo.repository.QuestionRepository;
import com.example.demo.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    @Autowired private QuizRepository quizRepo;
    @Autowired private QuestionRepository questionRepo;

    @GetMapping
    public List<Quiz> getAll() {
        return quizRepo.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Quiz> createQuiz(@RequestBody Quiz quiz) {
        Quiz saved = quizRepo.save(quiz);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public Quiz getQuiz(@PathVariable Long id) {
        return quizRepo.findById(id).orElseThrow();
    }

    // ✅ NEW: Attempt quiz and get score
    @PostMapping("/submit")
    public ResponseEntity<String> submitQuiz(@RequestBody QuizSubmission submission) {
        Optional<Quiz> quizOptional = quizRepo.findById(submission.getQuizId());

        if (quizOptional.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid quiz ID");
        }

        int score = 0;
        for (UserAnswer answer : submission.getAnswers()) {
            Question question = questionRepo.findById(answer.getQuestionId()).orElse(null);
            if (question != null && question.getCorrectAnswer().equalsIgnoreCase(answer.getSelectedAnswer())) {
                score++;
            }
        }

        return ResponseEntity.ok("Score: " + score + " out of " + submission.getAnswers().size());
    }
}
