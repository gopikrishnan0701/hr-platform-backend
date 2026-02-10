package com.hrplatform.backend.service;

import com.hrplatform.backend.dto.AdminStatsResponse;
import com.hrplatform.backend.repository.ApplicationRepository;
import com.hrplatform.backend.repository.JobRepository;
import com.hrplatform.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class AdminStatsService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public AdminStatsService(UserRepository userRepository,
                             JobRepository jobRepository,
                             ApplicationRepository applicationRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    public AdminStatsResponse getAdminStats() {

        // 🔹 Totals
        long totalUsers = userRepository.count();
        long totalJobs = jobRepository.count();
        long totalApplications = applicationRepository.count();

        // 🔹 Applications grouped by status
        Map<String, Long> applicationsByStatus = new LinkedHashMap<>();
        applicationsByStatus.put("PENDING",
                applicationRepository.countByStatus("PENDING"));
        applicationsByStatus.put("SELECTED",
                applicationRepository.countByStatus("SELECTED"));
        applicationsByStatus.put("REJECTED",
                applicationRepository.countByStatus("REJECTED"));

        // 🔹 Jobs grouped by status
        Map<String, Long> jobsByStatus = new LinkedHashMap<>();
        jobsByStatus.put("OPEN",
                jobRepository.countByStatus("OPEN"));
        jobsByStatus.put("CLOSED",
                jobRepository.countByStatus("CLOSED"));

        return new AdminStatsResponse(
                totalUsers,
                totalJobs,
                totalApplications,
                applicationsByStatus,
                jobsByStatus
        );
    }
}
