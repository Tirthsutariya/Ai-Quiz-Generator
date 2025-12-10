package com.Quiz.Ai_quiz.Controller;

import com.Quiz.Ai_quiz.Dto.AuthDTO.LoginRequestDTO;
import com.Quiz.Ai_quiz.Dto.AuthDTO.LoginResponseDTO;
import com.Quiz.Ai_quiz.Dto.AuthDTO.SignupRequestDTO;
import com.Quiz.Ai_quiz.Dto.AuthDTO.SignupResponseDTO;
import com.Quiz.Ai_quiz.Service.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDTO> signup(@RequestBody SignupRequestDTO signupRequestDTO){
        return ResponseEntity.ok(authService.signup(signupRequestDTO));

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO,
                                                  HttpServletResponse response) {

        LoginResponseDTO loginResponse = authService.login(loginRequestDTO);

        // Create Cookie
        Cookie cookie = new Cookie("jwt", loginResponse.getJwt());
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(24 * 60 * 60);  // 24 hours
        response.addCookie(cookie);

        // Return response as usual
        return ResponseEntity.ok(loginResponse);
    }

}
