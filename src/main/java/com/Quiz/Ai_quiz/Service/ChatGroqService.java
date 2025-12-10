package com.Quiz.Ai_quiz.Service;

import com.Quiz.Ai_quiz.Entity.Question;
import com.Quiz.Ai_quiz.Entity.QuizSession;
import com.Quiz.Ai_quiz.Repo.QuestionSaveRepo;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ChatGroqService {

    @Value("${spring.ai.openai.api-key}")
    private String apiKey;   // your Gemini/Groq API key
    private final QuestionSaveRepo questionSaveRepo;


    public List<Question> generateMcq(String subject, String difficulty, int count,QuizSession session) {

        String prompt = String.format("""
                    Generate EXACTLY %d MCQ questions in STRICT JSON format:
                    {
                      "questions": [
                        {
                          "question": "Question text?",
                          "optionA": "A",
                          "optionB": "B",
                          "optionC": "C",
                          "optionD": "D",
                          "correctOption": "A"
                        }
                      ]
                    }
                
                    Rules:
                    - Subject: %s
                    - Difficulty: %s
                    - correctOption must be one of A,B,C,D
                    - Return only JSON. No markdown.
                """, count, subject, difficulty);

        Client client = Client.builder()
                .apiKey(apiKey)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);

        String aiText = response.text().trim();
        System.out.println(aiText);
        List<Question> questions = new ArrayList<>();

        try {
            JsonNode root = new com.fasterxml.jackson.databind.ObjectMapper().readTree(aiText);
            JsonNode qNodes = root.get("questions");

            if (qNodes == null || !qNodes.isArray()) {
                throw new RuntimeException("Invalid JSON from AI!");
            }

            for (JsonNode q : qNodes) {
                Question question = new Question();
                question.setQuestionText(q.get("question").asText());
                question.setOptionA(q.get("optionA").asText());
                question.setOptionB(q.get("optionB").asText());
                question.setOptionC(q.get("optionC").asText());
                question.setOptionD(q.get("optionD").asText());
                question.setCorrectOption(q.get("correctOption").asText());
                question.setSession(session);

                questions.add(question);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI JSON: " + e.getMessage());
        }
        System.out.println(questions);

        questionSaveRepo.saveAll(questions);
        return questions;



    }

}
