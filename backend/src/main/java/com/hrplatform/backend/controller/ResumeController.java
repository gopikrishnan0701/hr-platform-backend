package com.hrplatform.backend.controller;

import com.hrplatform.backend.dto.ResumeUploadRequest;
import com.hrplatform.backend.model.Resume;
import com.hrplatform.backend.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
@CrossOrigin
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload")
    public Resume uploadResume(@RequestBody ResumeUploadRequest request) {
        return resumeService.saveResume(
                request.getCandidateId(),
                request.getCandidateName(),
                request.getFileName(),
                request.getFileType(),
                request.getResumeText()
        );
    }

    @GetMapping("/{candidateId}")
    public Resume getResume(@PathVariable String candidateId) {
        return resumeService.getResumeByCandidate(candidateId);
    }
}

