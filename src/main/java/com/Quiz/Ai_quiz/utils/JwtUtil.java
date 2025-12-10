package com.Quiz.Ai_quiz.utils;

import com.Quiz.Ai_quiz.Entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String jwtSecretkey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretkey.getBytes(StandardCharsets.UTF_8));


    }

    public String generateAccessToken(User user){
        // 24 hours from now in milliseconds
        long expirationMillis = 24 * 60 * 60 * 1000;
        Date expiryDate = new Date(System.currentTimeMillis() + expirationMillis);

        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("userId", user.getId().toString())
                .setIssuedAt(new Date())       // current time
                .setExpiration(expiryDate)     // exactly 24 hours from now
                .signWith(getSecretKey())
                .compact();
    }


    public String getUsernameFromToken(String token) {
        Claims claims= Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }
}
