package com.Quiz.Ai_quiz.Service;

import com.Quiz.Ai_quiz.Dto.AuthDTO.LoginRequestDTO;
import com.Quiz.Ai_quiz.Dto.AuthDTO.LoginResponseDTO;
import com.Quiz.Ai_quiz.Dto.AuthDTO.SignupRequestDTO;
import com.Quiz.Ai_quiz.Dto.AuthDTO.SignupResponseDTO;
import com.Quiz.Ai_quiz.Entity.User;
import com.Quiz.Ai_quiz.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Quiz.Ai_quiz.utils.JwtUtil;


@Service
@RequiredArgsConstructor
public class AuthService {

private final UserRepo userRepo;
private final PasswordEncoder passwordEncoder;
private final AuthenticationManager authenticationManager;
private final JwtUtil jwtUtil;


    public SignupResponseDTO signup(SignupRequestDTO signupRequestDTO){
        User user= userRepo.findByUsername(signupRequestDTO.getUsername()).orElse(null);

        if(user!=null) throw new IllegalArgumentException("User already exist");


        User newUser =new User();
        newUser.setUsername(signupRequestDTO.getUsername());
        newUser.setPassword(passwordEncoder.encode(signupRequestDTO.getPassword()));

        newUser=  userRepo.save(newUser);
        return new SignupResponseDTO(newUser.getId(),newUser.getUsername());
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication =authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(),loginRequestDTO.getPassword())
        );
        User user = (User) authentication.getPrincipal();

    String token = jwtUtil.generateAccessToken(user);




    return new LoginResponseDTO(user.getId(),token);

    }

}
