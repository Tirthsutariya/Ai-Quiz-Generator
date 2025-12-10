package com.Quiz.Ai_quiz.Controller;

import com.Quiz.Ai_quiz.Dto.QuizDTO.*;
import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Service.HistoryService;
import com.Quiz.Ai_quiz.Service.QuizSessionService;
import com.Quiz.Ai_quiz.Service.UserAnswerService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/quiz")
public class QuizController {

    private final QuizSessionService quizSessionService;
    private final UserAnswerService userAnswerService;
    private final HistoryService historyService;
    @PostMapping("/start")
    public ResponseEntity<QuizResponseDTO> quizSessionStart(
            @RequestBody QuizStartRequestDTO quizStartRequestDTO,
            @CookieValue(name = "jwt", required = false) String jwtToken
    ) {
        return ResponseEntity.ok(quizSessionService.startquiz(quizStartRequestDTO, jwtToken));
    }

    @PostMapping("/submit")
    public ResponseEntity<List<UserAnswerResponseDTO>> submitAnswer(
            @RequestBody SubmitAnswerRequestDTO requestDTO,
            @CookieValue(name = "jwt", required = false) String jwtToken
    ) {
        // Call service to save the answer and get response DTO
        List<UserAnswerResponseDTO> responseDTO =  userAnswerService.submitAnswer(requestDTO, jwtToken);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/history")
    public ResponseEntity<List<QuizSession>> history(
            @CookieValue(name = "jwt", required = false) String jwtToken
    ){
        List<QuizSession> history= historyService.getHistory(jwtToken);
        return ResponseEntity.ok(history);
    }




}
