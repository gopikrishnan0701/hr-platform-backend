package com.hrplatform.backend.controller;

import com.hrplatform.backend.dto.AdminAiStatsDTO;
import com.hrplatform.backend.service.AdminAiStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminAiStatsController {

    private final AdminAiStatsService adminAiStatsService;

    @GetMapping("/ai-stats")
    public AdminAiStatsDTO getAiStats() {
        return adminAiStatsService.getAiStats();
    }
}
