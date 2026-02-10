package com.hrplatform.backend.controller;

import com.hrplatform.backend.model.Application;
import com.hrplatform.backend.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    //  APPLY WITH RESUME TEXT
    @PostMapping("/apply/{jobId}")
    public ResponseEntity<Application> applyForJob(
            @PathVariable String jobId,
            Authentication authentication) {

        String email = authentication.getName();

        Application application = applicationService.apply(jobId, email);

        return ResponseEntity.ok(application);
    }

}
