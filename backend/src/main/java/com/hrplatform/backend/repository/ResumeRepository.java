package com.hrplatform.backend.repository;

import com.hrplatform.backend.model.Resume;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ResumeRepository extends MongoRepository<Resume, String> {

    Optional<Resume> findByCandidateId(String candidateId);
}
