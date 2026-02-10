package com.hrplatform.backend.dto;

public class SkillCountDTO {

    private String skill;
    private long count;

    public SkillCountDTO(String skill, long count) {
        this.skill = skill;
        this.count = count;
    }

    public String getSkill() { return skill; }
    public long getCount() { return count; }
}
