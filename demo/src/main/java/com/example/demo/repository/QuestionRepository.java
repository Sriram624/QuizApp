package com.example.demo.repository;

import com.example.demo.Entity.Question;
import com.example.demo.Entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question,Long> {
}
