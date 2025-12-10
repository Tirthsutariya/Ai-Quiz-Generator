package com.Quiz.Ai_quiz.Dto.QuizDTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class QuizStartRequestDTO {

    private String subject;
    private String difficulty;
    private int totalQuestions;
}
