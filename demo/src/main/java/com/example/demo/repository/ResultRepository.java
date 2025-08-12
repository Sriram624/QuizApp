package com.example.demo.repository;

import com.example.demo.Entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result,Long> {
    List<Result> findByUserUsername(String username);
    List<Result> findByQuizId(Long quizId);

}
