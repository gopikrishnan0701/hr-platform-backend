package com.hrplatform.backend.service;

import com.hrplatform.backend.dto.AdminAiStatsDTO;
import com.hrplatform.backend.dto.SkillCountDTO;
import com.hrplatform.backend.model.Application;
import com.hrplatform.backend.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminAiStatsService {

    private final ApplicationRepository applicationRepository;

    public AdminAiStatsDTO getAiStats() {

        List<Application> apps = applicationRepository.findAll();

        AdminAiStatsDTO dto = new AdminAiStatsDTO();

        dto.setTotalApplications(apps.size());

        double avgScore = apps.stream()
                .filter(a -> a.getMatchScore() != null)
                .mapToInt(Application::getMatchScore)
                .average()
                .orElse(0);
        dto.setAverageScore(Math.round(avgScore));

        dto.setShortlistedCount(apps.stream().filter(a -> "SHORTLISTED".equals(a.getStatus())).count());
        dto.setRejectedCount(apps.stream().filter(a -> "REJECTED".equals(a.getStatus())).count());

        Map<String, Long> scoreDist = new LinkedHashMap<>();
        scoreDist.put("80-100", apps.stream().filter(a -> a.getMatchScore() != null && a.getMatchScore() >= 80).count());
        scoreDist.put("60-79", apps.stream().filter(a -> a.getMatchScore() != null && a.getMatchScore() >= 60 && a.getMatchScore() < 80).count());
        scoreDist.put("40-59", apps.stream().filter(a -> a.getMatchScore() != null && a.getMatchScore() >= 40 && a.getMatchScore() < 60).count());
        scoreDist.put("0-39", apps.stream().filter(a -> a.getMatchScore() != null && a.getMatchScore() < 40).count());
        dto.setScoreDistribution(scoreDist);

        Map<String, Long> skillCounts = apps.stream()
                .filter(a -> a.getMissingSkills() != null)
                .flatMap(a -> a.getMissingSkills().stream())
                .collect(Collectors.groupingBy(skill -> skill, Collectors.counting()));

        List<SkillCountDTO> topSkills = skillCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(e -> new SkillCountDTO(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

        dto.setTopMissingSkills(topSkills);

        return dto;
    }
}
