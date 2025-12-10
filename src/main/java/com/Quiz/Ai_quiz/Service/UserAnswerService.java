package com.Quiz.Ai_quiz.Service;

import com.Quiz.Ai_quiz.Dto.QuizDTO.SubmitAnswerRequestDTO;
import com.Quiz.Ai_quiz.Dto.QuizDTO.UserAnswerResponseDTO;
import com.Quiz.Ai_quiz.Entity.Question;
import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Entity.User;
import com.Quiz.Ai_quiz.Entity.UserAnswer;
import com.Quiz.Ai_quiz.Repo.QuestionSaveRepo;
import com.Quiz.Ai_quiz.Repo.QuizSessionRepo;
import com.Quiz.Ai_quiz.Repo.UserAnswerRepo;
import com.Quiz.Ai_quiz.Repo.UserRepo;
import com.Quiz.Ai_quiz.utils.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class UserAnswerService {

    private final JwtUtil jwtUtil;
    private final UserRepo userRepo;
    private final QuizSessionRepo quizSessionRepo;
    private final QuestionSaveRepo questionSaveRepo;
    private final UserAnswerRepo userAnswerRepo;

    public List<UserAnswerResponseDTO> submitAnswer(SubmitAnswerRequestDTO requestDTO, String jwtToken) {

        if (jwtToken == null) {
            throw new RuntimeException("JWT token not found");
        }


        String username = jwtUtil.getUsernameFromToken(jwtToken);
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));


        QuizSession session = quizSessionRepo.findById(requestDTO.getSessionId())
                .orElseThrow(() -> new RuntimeException("Quiz session not found"));

        if ((session.getStatus().equalsIgnoreCase("Finished"))) {
            throw new RuntimeException("Cannot submit answers. This quiz session is already closed.");
        }

        List<UserAnswerResponseDTO> responseList = new ArrayList<>();
        int score=0;


        for (SubmitAnswerRequestDTO.QuestionAnswer qa : requestDTO.getAnswers()) {

            // Fetch question
            Question question = questionSaveRepo.findById(qa.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found"));

            // Create UserAnswer entity
            UserAnswer answer = new UserAnswer();
            answer.setQ_session(session);
            answer.setQuestion(question);
            answer.setSelectedOption(qa.getSelectedOption());
            answer.setIsCorrect(question.getCorrectOption().equalsIgnoreCase(qa.getSelectedOption()));
            if (question.getCorrectOption().equals(answer.getSelectedOption())) {
                score++;
            }

            session.setScore(score);

            session.setStatus("Finished");
            quizSessionRepo.save(session);
            userAnswerRepo.save(answer);

            // Add to response DTO
            responseList.add(new UserAnswerResponseDTO(
                    answer.getId(),
                    session.getId(),
                    question.getId(),
                    answer.getSelectedOption(),
                    answer.getIsCorrect(),
                    session.getScore()
            ));
        }

        return responseList;
    }
}
