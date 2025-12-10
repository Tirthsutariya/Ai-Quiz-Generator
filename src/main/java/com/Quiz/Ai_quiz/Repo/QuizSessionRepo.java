package com.Quiz.Ai_quiz.Repo;

import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizSessionRepo extends JpaRepository<QuizSession,Long> {
    List<QuizSession> findAllByUser(User user);
}
