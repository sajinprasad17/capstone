package com.arrear.risk_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=";

    public String getSuggestions(List<String> weakSubjects) {
        String subjects = String.join(", ", weakSubjects);
        return "📚 Study Plan for: " + subjects + "\n\n" +
                "Week 1: Focus on basics — revise notes and complete pending assignments.\n" +
                "Week 2: Practice previous year questions for each topic.\n" +
                "Week 3: Group study and doubt clearing sessions.\n" +
                "Week 4: Mock tests and revision of weak areas.\n\n" +
                "💡 Tip: Attend all remaining classes and maintain 75%+ attendance to be eligible for exams.";
    }

    // public String getSuggestions(List<String> weakSubjects) {
    // String prompt = "A student is at risk of failing in the following subjects: "
    // + String.join(", ", weakSubjects)
    // + ". Give a short, practical weekly study plan with specific tips for each
    // subject. Keep it simple and motivating.";

    // Map<String, Object> textPart = new HashMap<>();
    // textPart.put("text", prompt);

    // Map<String, Object> part = new HashMap<>();
    // part.put("parts", List.of(textPart));

    // Map<String, Object> body = new HashMap<>();
    // body.put("contents", List.of(part));

    // HttpHeaders headers = new HttpHeaders();
    // headers.setContentType(MediaType.APPLICATION_JSON);

    // HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
    // RestTemplate restTemplate = new RestTemplate();

    // try {
    // ResponseEntity<Map> response = restTemplate.postForEntity(
    // GEMINI_URL + apiKey, request, Map.class);

    // Map responseBody = response.getBody();
    // List candidates = (List) responseBody.get("candidates");
    // Map candidate = (Map) candidates.get(0);
    // Map content = (Map) candidate.get("content");
    // List parts = (List) content.get("parts");
    // Map firstPart = (Map) parts.get(0);
    // return (String) firstPart.get("text");

    // } catch (Exception e) {
    // return "Could not generate suggestions. Please try again later.";
    // }
    // }
}