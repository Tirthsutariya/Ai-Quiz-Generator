package com.Quiz.Ai_quiz.Dto.QuizDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserAnswerResponseDTO {

    private Long id;
    private Long sessionId;
    private Long questionId;
    private String selectedOption;
    private Boolean isCorrect;
    private int score;

}
