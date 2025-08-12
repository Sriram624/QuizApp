package com.example.demo.Entity;

import java.util.Map;

public class QuizSubmissionRequest {
    private Long quizId;
    private Map<Long, String> answers; // key = questionId, value = selectedAnswer

    public Map<Long, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, String> answers) {
        this.answers = answers;
    }

    public Long getQuizId() {
        return quizId;
    }

    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }

    // getters and setters
}