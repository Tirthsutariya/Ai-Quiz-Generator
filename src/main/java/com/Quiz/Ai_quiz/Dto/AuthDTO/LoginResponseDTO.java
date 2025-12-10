package com.Quiz.Ai_quiz.Dto.AuthDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class LoginResponseDTO {

    private Long id;
    private String jwt;
}
