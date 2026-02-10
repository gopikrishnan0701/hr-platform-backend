package com.hrplatform.backend.dto;

import lombok.Data;

@Data
public class ResumeUploadRequest {

    private String candidateId;
    private String candidateName;
    private String fileName;
    private String fileType;
    private String resumeText;
}

