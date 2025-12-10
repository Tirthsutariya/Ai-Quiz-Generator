package com.Quiz.Ai_quiz.Service;

import com.Quiz.Ai_quiz.Dto.QuizDTO.QuizResponseDTO;
import com.Quiz.Ai_quiz.Dto.QuizDTO.QuizStartRequestDTO;
import com.Quiz.Ai_quiz.Entity.Question;
import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Entity.User;
import com.Quiz.Ai_quiz.Repo.QuizSessionRepo;
import com.Quiz.Ai_quiz.Repo.UserRepo;
import com.Quiz.Ai_quiz.utils.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class QuizSessionService {

    private final UserRepo userRepo;
    private final QuizSessionRepo quizSessionRepo;
    private final ChatGroqService chatGroqService;
    private final JwtUtil jwtUtil;
    public QuizResponseDTO startquiz(QuizStartRequestDTO quizStartRequestDTO, String jwtToken) {

        if (jwtToken == null) {
            throw new RuntimeException("JWT token not found in cookie");
        }

        // extract username from token
        String username = jwtUtil.getUsernameFromToken(jwtToken);

        // fetch user
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        QuizSession session = new QuizSession();
        session.setUser(user);
        session.setSubject(quizStartRequestDTO.getSubject());
        session.setDifficulty(quizStartRequestDTO.getDifficulty());
        session.setTotalQuestions(quizStartRequestDTO.getTotalQuestions());
        session.setScore(null);

        session.setStatus("Active");

        quizSessionRepo.save(session);

        List<Question> questions=  chatGroqService.generateMcq(session.getSubject(), session.getDifficulty(), session.getTotalQuestions(), session);



        return new QuizResponseDTO(session.getId(),questions);
    }

}
