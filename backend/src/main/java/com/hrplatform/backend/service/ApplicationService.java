package com.hrplatform.backend.service;

import com.hrplatform.backend.dto.AdminApplicationDTO;
import com.hrplatform.backend.model.Application;
import com.hrplatform.backend.model.Job;
import com.hrplatform.backend.model.Resume;
import com.hrplatform.backend.repository.ApplicationRepository;
import com.hrplatform.backend.repository.JobRepository;
import com.hrplatform.backend.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final ResumeRepository resumeRepository;   // 🔥 NEW
    private final AiServiceClient aiServiceClient;

    // ================= APPLY FOR JOB (AI ENABLED) =================
    public Application apply(String jobId, String email) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Optional<Application> existing = applicationRepository
                .findByJobIdAndApplicantEmail(jobId, email);

        if (existing.isPresent()) {
            throw new RuntimeException("You have already applied for this job");
        }

        // 🔍 Fetch resume from DB
        Resume resume = resumeRepository.findByCandidateId(email).orElse(null);

        Application app = new Application();
        app.setJobId(jobId);
        app.setApplicantEmail(email);

        app.setJobTitleSnapshot(job.getTitle());
        app.setCompanySnapshot(job.getCompany());
        app.setLocationSnapshot(job.getLocation());

        app.setStatus("APPLIED");
        app.setAppliedAt(LocalDateTime.now());
        app.setUpdatedAt(LocalDateTime.now());

        // 🤖 AI Resume Matching
        try {
            if (resume != null) {
                Map<String, Object> aiResult = aiServiceClient.callResumeMatch(
                        resume.getResumeText(),
                        job.getDescription()
                );

                if (aiResult != null) {
                    app.setMatchScore((Integer) aiResult.get("match_score"));
                    app.setAiSummary((String) aiResult.get("analysis"));
                    app.setMatchedSkills((List<String>) aiResult.get("matched_skills"));
                    app.setMissingSkills((List<String>) aiResult.get("missing_skills"));
                }
            }
        } catch (Exception e) {
            System.out.println("⚠ AI service failed, saving without AI data");
        }

        return applicationRepository.save(app);
    }

    // ================= GET APPLIED JOB IDs =================
    public List<String> getAppliedJobIds(String email) {
        return applicationRepository.findByApplicantEmail(email)
                .stream()
                .map(Application::getJobId)
                .toList();
    }

    // ================= ADMIN: UPDATE STATUS =================
    public Application updateStatus(String applicationId, String status) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(status);
        app.setUpdatedAt(LocalDateTime.now());

        return applicationRepository.save(app);
    }

    // ================= ADMIN DASHBOARD =================

    private AdminApplicationDTO mapToAdminDTO(Application app) {
        AdminApplicationDTO dto = new AdminApplicationDTO();

        dto.setId(app.getId());
        dto.setCandidateName(app.getApplicantEmail());
        dto.setEmail(app.getApplicantEmail());
        dto.setStatus(app.getStatus());
        dto.setAppliedDate(app.getAppliedAt());

        dto.setJobTitle(app.getJobTitleSnapshot());
        dto.setCompany(app.getCompanySnapshot());
        dto.setLocation(app.getLocationSnapshot());

        // 🤖 AI DATA
        dto.setMatchScore(app.getMatchScore());
        dto.setAiSummary(app.getAiSummary());

        return dto;
    }


    public Page<AdminApplicationDTO> getAllApplicationsAdminDTO(Pageable pageable) {
        return applicationRepository.findAll(pageable)
                .map(this::mapToAdminDTO);
    }

    public Page<AdminApplicationDTO> getApplicationsByStatusAdminDTO(String status, Pageable pageable) {
        return applicationRepository.findByStatus(status, pageable)
                .map(this::mapToAdminDTO);
    }

    public Application getApplicationById(String id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
    }
}
