package com.hrplatform.backend.dto;

import java.util.List;
import java.util.Map;

public class AdminAiStatsDTO {

    private long totalApplications;
    private double averageScore;
    private long shortlistedCount;
    private long rejectedCount;
    private Map<String, Long> scoreDistribution;
    private List<SkillCountDTO> topMissingSkills;

    // Getters & Setters
    public long getTotalApplications() { return totalApplications; }
    public void setTotalApplications(long totalApplications) { this.totalApplications = totalApplications; }

    public double getAverageScore() { return averageScore; }
    public void setAverageScore(double averageScore) { this.averageScore = averageScore; }

    public long getShortlistedCount() { return shortlistedCount; }
    public void setShortlistedCount(long shortlistedCount) { this.shortlistedCount = shortlistedCount; }

    public long getRejectedCount() { return rejectedCount; }
    public void setRejectedCount(long rejectedCount) { this.rejectedCount = rejectedCount; }

    public Map<String, Long> getScoreDistribution() { return scoreDistribution; }
    public void setScoreDistribution(Map<String, Long> scoreDistribution) { this.scoreDistribution = scoreDistribution; }

    public List<SkillCountDTO> getTopMissingSkills() { return topMissingSkills; }
    public void setTopMissingSkills(List<SkillCountDTO> topMissingSkills) { this.topMissingSkills = topMissingSkills; }
}
