package com.hrplatform.backend.repository;

import com.hrplatform.backend.model.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends MongoRepository<Job, String> {

    // 🔹 Job listing & filtering
    Page<Job> findByStatus(String status, Pageable pageable);

    // 🔹 Admin stats
    long countByStatus(String status);
}
