package com.hrplatform.backend.controller;

import com.hrplatform.backend.dto.AdminApplicationDTO;
import com.hrplatform.backend.model.Application;
import com.hrplatform.backend.service.ApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/applications")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('ADMIN')")
public class AdminApplicationController {

    private final ApplicationService applicationService;

    public AdminApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // ✅ get all applications as DTO with optional status filter + pagination
    @GetMapping
    public Page<AdminApplicationDTO> getAll(
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        if (status.equalsIgnoreCase("ALL")) {
            return applicationService.getAllApplicationsAdminDTO(PageRequest.of(page, size));
        }

        return applicationService.getApplicationsByStatusAdminDTO(
                status.toUpperCase(),
                PageRequest.of(page, size)
        );
    }

    // ✅ IMPORTANT: update candidate status
    // ✅ FRONTEND expects BODY {status:"SHORTLISTED"} so we accept @RequestBody
    @PutMapping("/{id}/status")
    public Application updateStatus(
            @PathVariable String id,
            @RequestBody StatusUpdateRequest request
    ) {
        return applicationService.updateStatus(id, request.getStatus().toUpperCase());
    }

    // ✅ small request class for update status
    public static class StatusUpdateRequest {
        private String status;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
    @GetMapping("/{id}")
    public Application getById(@PathVariable String id) {
        return applicationService.getApplicationById(id);
    }

}
