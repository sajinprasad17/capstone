package com.arrear.risk_backend.controller;

import com.arrear.risk_backend.model.RiskScore;
import com.arrear.risk_backend.repository.RiskScoreRepository;
import com.arrear.risk_backend.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/suggest")
@CrossOrigin(origins = "*")
public class SuggestionController {

    @Autowired
    private RiskScoreRepository riskScoreRepository;

    @Autowired
    private GeminiService geminiService;

    @GetMapping("/{studentId}")
    public ResponseEntity<?> getSuggestions(@PathVariable Long studentId) {

        List<RiskScore> riskScores = riskScoreRepository.findByStudentId(studentId);

        // Filter only HIGH and MEDIUM risk subjects
        List<String> weakSubjects = riskScores.stream()
                .filter(r -> r.getRiskLevel().equals("HIGH") || r.getRiskLevel().equals("MEDIUM"))
                .map(RiskScore::getSubjectName)
                .collect(Collectors.toList());

        if (weakSubjects.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Great job! No at-risk subjects found.");
            return ResponseEntity.ok(response);
        }

        String suggestions = geminiService.getSuggestions(weakSubjects);

        Map<String, Object> response = new HashMap<>();
        response.put("weakSubjects", weakSubjects);
        response.put("suggestions", suggestions);

        return ResponseEntity.ok(response);
    }
}