package com.example.demo.controller;

import com.example.demo.Entity.Question;
import com.example.demo.repository.QuestionRepository;
import com.example.demo.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    @Autowired QuestionRepository quesRepo;
    @Autowired
    private QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }
    @PostMapping
    public ResponseEntity<?> createQuestion(@RequestBody Question question) {
        System.out.println(question);
        return ResponseEntity.ok(quesRepo.save(question));
    }
}
