package com.Quiz.Ai_quiz.Repo;

import com.Quiz.Ai_quiz.Entity.Question;
import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionSaveRepo extends JpaRepository<Question,Long> {

}
