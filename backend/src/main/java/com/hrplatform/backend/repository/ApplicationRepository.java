package com.hrplatform.backend.repository;

import com.hrplatform.backend.model.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends MongoRepository<Application, String> {

    // =========================
    // USER APPLICATION LOGIC
    // =========================
    Optional<Application> findByJobIdAndApplicantEmail(String jobId, String applicantEmail);

    List<Application> findByApplicantEmail(String applicantEmail);

    // =========================
    // ADMIN FILTERING / SEARCH
    // =========================
    Page<Application> findByStatus(String status, Pageable pageable);

    Page<Application> findByApplicantEmailContainingIgnoreCase(String email, Pageable pageable);

    Page<Application> findByStatusAndApplicantEmailContainingIgnoreCase(
            String status,
            String email,
            Pageable pageable
    );

    // =========================
    // ADMIN STATS
    // =========================
    long countByStatus(String status);
}
