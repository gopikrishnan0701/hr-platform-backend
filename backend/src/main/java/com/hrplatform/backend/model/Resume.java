package com.hrplatform.backend.model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "resumes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Resume {

    @Id
    private String id;

    private String candidateId;      // Reference to User ID
    private String candidateName;    // Optional, for admin view

    private String fileName;
    private String fileType;

    private String resumeText;       // 🔥 THIS is what AI will read

    private LocalDateTime uploadedAt;
}
