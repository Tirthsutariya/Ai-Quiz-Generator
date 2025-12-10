package com.Quiz.Ai_quiz.Dto.QuizDTO;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class SubmitAnswerRequestDTO {
    private Long sessionId; // Quiz session id
    private List<QuestionAnswer> answers;

    @Data
    @AllArgsConstructor
    public static class QuestionAnswer {
        private Long questionId;
        private String selectedOption;
    }
}
