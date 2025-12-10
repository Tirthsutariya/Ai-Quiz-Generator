package com.Quiz.Ai_quiz.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String questionText;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    private String correctOption;   // "A", "B", "C", or "D"

    @ManyToOne
    @JoinColumn(name = "session_id")
    @JsonIgnore
    private QuizSession session;
}
