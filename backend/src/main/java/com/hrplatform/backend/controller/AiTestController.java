package com.hrplatform.backend.controller;

import com.hrplatform.backend.service.AiServiceClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/test-ai")
public class AiTestController {

    private final AiServiceClient aiServiceClient;

    public AiTestController(AiServiceClient aiServiceClient) {
        this.aiServiceClient = aiServiceClient;
    }

    @GetMapping("/resume-match")
    public Map<String, Object> testResumeMatch() {
        return aiServiceClient.callResumeMatch(
                "Python backend developer with FastAPI and MongoDB",
                "Backend engineer skilled in Python, FastAPI, Docker and AWS"
        );
    }
}
