package com.hrplatform.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class AiCandidateFeedbackResponse {
    private String name;
    private String role;
    private int matchScore;
    private List<String> strengths;
    private List<String> skillGaps;
    private List<String> suggestions;
    private List<String> interviewTips;
}