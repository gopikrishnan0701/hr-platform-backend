package com.hrplatform.backend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdminStatsResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private long totalUsers;
    private long totalJobs;
    private long totalApplications;

    private Map<String, Long> applicationsByStatus;
    private Map<String, Long> jobsByStatus;

    public AdminStatsResponse() {
    }

    public AdminStatsResponse(long totalUsers,
                              long totalJobs,
                              long totalApplications,
                              Map<String, Long> applicationsByStatus,
                              Map<String, Long> jobsByStatus) {
        this.totalUsers = totalUsers;
        this.totalJobs = totalJobs;
        this.totalApplications = totalApplications;
        this.applicationsByStatus = applicationsByStatus;
        this.jobsByStatus = jobsByStatus;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(long totalJobs) {
        this.totalJobs = totalJobs;
    }

    public long getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(long totalApplications) {
        this.totalApplications = totalApplications;
    }

    public Map<String, Long> getApplicationsByStatus() {
        return applicationsByStatus;
    }

    public void setApplicationsByStatus(Map<String, Long> applicationsByStatus) {
        this.applicationsByStatus = applicationsByStatus;
    }

    public Map<String, Long> getJobsByStatus() {
        return jobsByStatus;
    }

    public void setJobsByStatus(Map<String, Long> jobsByStatus) {
        this.jobsByStatus = jobsByStatus;
    }
}
