package com.Quiz.Ai_quiz.Service;

import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Entity.User;
import com.Quiz.Ai_quiz.Repo.QuizSessionRepo;
import com.Quiz.Ai_quiz.Repo.UserRepo;
import com.Quiz.Ai_quiz.utils.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HistoryService {

    private final JwtUtil jwtUtil;
    private final UserRepo userRepo;
    private final QuizSessionRepo quizSessionRepo;
    public List<QuizSession> getHistory(String jwtToken){

        if (jwtToken == null) {
            throw new RuntimeException("JWT token not found in cookie");
        }

        // extract username from token
        String username = jwtUtil.getUsernameFromToken(jwtToken);

        User user = userRepo.findByUsername(username) .orElseThrow(() -> new RuntimeException("User not found"));
        Long user_id=user.getId();

        List<QuizSession> sessions = quizSessionRepo.findAllByUser(user);

        return sessions;




    }
}
