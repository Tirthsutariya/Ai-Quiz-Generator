package com.Quiz.Ai_quiz.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuizSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")                    // foreign key to User
    private User user;

    private String subject;                          // e.g., Java, Spring Boot
    private String difficulty;                       // easy, medium, hard
    private int totalQuestions;
    private String status;// number of generated questions

    private Integer score;                           // score after submission
}
