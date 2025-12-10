package com.Quiz.Ai_quiz.Dto.AuthDTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class LoginRequestDTO {

    private String username;
    private String password;
}
