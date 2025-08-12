package com.example.demo.controller;

import com.example.demo.Entity.Quiz;
import com.example.demo.Entity.Result;
import com.example.demo.Entity.User;
import com.example.demo.repository.QuizRepository;
import com.example.demo.repository.ResultRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/result")
public class ResultController {

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private UserRepository userRepository;

    // Existing: Submit result
    @PostMapping("/submit/{quizId}")
    public ResponseEntity<Result> submitResult(@PathVariable Long quizId, @RequestParam int score, Authentication auth) {
        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        Quiz quiz = quizRepository.findById(quizId).orElseThrow();

        Result result = new Result();
        result.setUser(user);
        result.setQuiz(quiz);
        result.setScore(score);
        result.setSubmittedAt(LocalDateTime.now());

        resultRepository.save(result);
        return ResponseEntity.ok(result);
    }


    @GetMapping("/my")
    public ResponseEntity<List<Result>> getMyResults(Authentication auth) {
        String username = auth.getName();
        return ResponseEntity.ok(resultRepository.findByUserUsername(username));
    }
}

