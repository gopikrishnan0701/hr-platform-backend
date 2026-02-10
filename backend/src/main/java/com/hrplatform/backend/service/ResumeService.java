package com.hrplatform.backend.service;

import com.hrplatform.backend.model.Resume;
import com.hrplatform.backend.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;

    public Resume saveResume(String candidateId,
                             String candidateName,
                             String fileName,
                             String fileType,
                             String resumeText) {

        Resume resume = Resume.builder()
                .candidateId(candidateId)
                .candidateName(candidateName)
                .fileName(fileName)
                .fileType(fileType)
                .resumeText(resumeText)
                .uploadedAt(LocalDateTime.now())
                .build();

        return resumeRepository.save(resume);
    }

    public Resume getResumeByCandidate(String candidateId) {
        return resumeRepository.findByCandidateId(candidateId).orElse(null);
    }
}

