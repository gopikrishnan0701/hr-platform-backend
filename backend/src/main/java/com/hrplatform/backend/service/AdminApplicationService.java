package com.hrplatform.backend.service;

import com.hrplatform.backend.model.Application;
import com.hrplatform.backend.repository.ApplicationRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class AdminApplicationService {

    private final ApplicationRepository applicationRepository;

    public AdminApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public Page<Application> getApplications(String status, String search, int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "appliedAt"));

        boolean hasStatus = status != null && !status.isBlank() && !status.equalsIgnoreCase("ALL");
        boolean hasSearch = search != null && !search.isBlank();

        if (hasStatus && hasSearch) {
            return applicationRepository.findByStatusAndApplicantEmailContainingIgnoreCase(status, search, pageable);
        }

        if (hasStatus) {
            return applicationRepository.findByStatus(status, pageable);
        }

        if (hasSearch) {
            return applicationRepository.findByApplicantEmailContainingIgnoreCase(search, pageable);
        }

        return applicationRepository.findAll(pageable);
    }

    public Application updateStatus(String applicationId, String newStatus) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found: " + applicationId));

        app.setStatus(newStatus);
        return applicationRepository.save(app);
    }
}
