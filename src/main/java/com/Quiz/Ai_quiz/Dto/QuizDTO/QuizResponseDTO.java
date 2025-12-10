package com.Quiz.Ai_quiz.Dto.QuizDTO;

import com.Quiz.Ai_quiz.Entity.Question;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class QuizResponseDTO {

    private final Long id;
    private final List<Question> question;

}
