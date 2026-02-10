package com.hrplatform.backend.service;

import com.hrplatform.backend.dto.AiCandidateFeedbackResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiFeedbackService {

    private final RestTemplate restTemplate;

    public AiCandidateFeedbackResponse generateFeedback(String candidateId) {

        // 🔹 TEMP — later fetch real data from DB
        String resumeText = "Sample resume text";
        String jobDescription = "Backend Developer role requiring Spring Boot and APIs";

        String aiServiceUrl = "http://localhost:8000/ai/candidate-feedback";

        Map<String, String> request = new HashMap<>();
        request.put("resume", resumeText);
        request.put("jobDescription", jobDescription);

        return restTemplate.postForObject(
                aiServiceUrl,
                request,
                AiCandidateFeedbackResponse.class
        );
    }
}

