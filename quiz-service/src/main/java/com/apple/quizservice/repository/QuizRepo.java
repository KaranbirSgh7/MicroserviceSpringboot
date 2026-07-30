package com.apple.quizservice.repository;

import com.apple.quizservice.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface QuizRepo extends JpaRepository<Quiz,Integer> {



}
