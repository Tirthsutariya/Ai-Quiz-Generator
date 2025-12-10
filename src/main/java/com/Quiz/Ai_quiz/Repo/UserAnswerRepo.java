package com.Quiz.Ai_quiz.Repo;

import com.Quiz.Ai_quiz.Entity.UserAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAnswerRepo extends JpaRepository<UserAnswer,Long> {
}
