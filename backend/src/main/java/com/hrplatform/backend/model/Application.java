package com.hrplatform.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "applications")
public class Application {

    @Id
    private String id;

    // 🔹 Core References
    private String jobId;
    private String applicantEmail;

    // 🔹 Job snapshot at apply time
    private String jobTitleSnapshot;
    private String companySnapshot;
    private String locationSnapshot;

    // 🔹 Status
    private String status; // APPLIED, SHORTLISTED, REJECTED

    // 🔹 AI Evaluation (USE THESE — already perfect)
    private Integer matchScore;          // overall score
    private String aiSummary;            // analysis text
    private List<String> matchedSkills;
    private List<String> missingSkills;

    // 🔹 Timestamps
    private LocalDateTime appliedAt;
    private LocalDateTime updatedAt;

    // ===== GETTERS & SETTERS =====

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public String getApplicantEmail() { return applicantEmail; }
    public void setApplicantEmail(String applicantEmail) { this.applicantEmail = applicantEmail; }

    public String getJobTitleSnapshot() { return jobTitleSnapshot; }
    public void setJobTitleSnapshot(String jobTitleSnapshot) { this.jobTitleSnapshot = jobTitleSnapshot; }

    public String getCompanySnapshot() { return companySnapshot; }
    public void setCompanySnapshot(String companySnapshot) { this.companySnapshot = companySnapshot; }

    public String getLocationSnapshot() { return locationSnapshot; }
    public void setLocationSnapshot(String locationSnapshot) { this.locationSnapshot = locationSnapshot; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }

    public String getAiSummary() { return aiSummary; }
    public void setAiSummary(String aiSummary) { this.aiSummary = aiSummary; }

    public List<String> getMatchedSkills() { return matchedSkills; }
    public void setMatchedSkills(List<String> matchedSkills) { this.matchedSkills = matchedSkills; }

    public List<String> getMissingSkills() { return missingSkills; }
    public void setMissingSkills(List<String> missingSkills) { this.missingSkills = missingSkills; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
