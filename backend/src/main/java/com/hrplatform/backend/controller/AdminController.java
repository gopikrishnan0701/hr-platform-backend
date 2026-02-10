package com.hrplatform.backend.controller;

import com.hrplatform.backend.dto.AdminStatsResponse;
import com.hrplatform.backend.service.AdminStatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    private final AdminStatsService adminStatsService;

    public AdminController(AdminStatsService adminStatsService) {
        this.adminStatsService = adminStatsService;
    }

    // ✅ DEBUG: check authority
    @GetMapping("/whoami")
    public Object whoami(Authentication authentication) {
        return authentication.getAuthorities();
    }



}
