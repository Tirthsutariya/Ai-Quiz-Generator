package com.Quiz.Ai_quiz.Entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserAnswer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "quiz session_id")
    private QuizSession q_session;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    private String selectedOption;   // A, B, C, D
    private Boolean isCorrect;       // true or false
}
