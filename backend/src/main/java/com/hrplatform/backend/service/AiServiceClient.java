package com.hrplatform.backend.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;





@Service
public class AiServiceClient {

    @Value("${ai.service.url}")
    private String aiBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Object> callResumeMatch(String resumeText, String jobDescription) {
        String url = aiBaseUrl + "/resume-match";
        return postRequest(url, resumeText, jobDescription);
    }

    public Map<String, Object> callSkillGap(String resumeText, String jobDescription) {
        String url = aiBaseUrl + "/skill-gap";
        return postRequest(url, resumeText, jobDescription);
    }

    public Map<String, Object> callInterviewQuestions(String resumeText, String jobDescription) {
        String url = aiBaseUrl + "/generate-questions";
        return postRequest(url, resumeText, jobDescription);
    }

    public Map<String, Object> generateInterviewQuestions(String resumeText, String jobDescription) {
        Map<String, String> body = new HashMap<>();
        body.put("resume_text", resumeText);
        body.put("job_description", jobDescription);

        return restTemplate.postForObject(aiBaseUrl + "/interview-questions", body, Map.class);
    }


    private Map<String, Object> postRequest(String url, String resumeText, String jobDescription) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = Map.of(
                "resume_text", resumeText,
                "job_description", jobDescription
        );

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }
}
