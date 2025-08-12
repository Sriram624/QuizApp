// src/main/java/com/example/demo/dto/QuizSubmission.java
package com.example.demo.dto;

import java.util.List;

public class QuizSubmission {
    private Long quizId;
    private List<UserAnswer> answers;

    public List<UserAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<UserAnswer> answers) {
        this.answers = answers;
    }

    public Long getQuizId() {
        return quizId;
    }

    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }

    // Getters and setters
}
