package com.hrplatform.backend.controller;

import com.hrplatform.backend.dto.AiCandidateFeedbackResponse;
import com.hrplatform.backend.service.AiFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@CrossOrigin
public class AiFeedbackController {

    private final AiFeedbackService aiFeedbackService;

    @GetMapping("/candidate-feedback/{candidateId}")
    public AiCandidateFeedbackResponse getCandidateFeedback(@PathVariable String candidateId) {
        return aiFeedbackService.generateFeedback(candidateId);
    }
}
