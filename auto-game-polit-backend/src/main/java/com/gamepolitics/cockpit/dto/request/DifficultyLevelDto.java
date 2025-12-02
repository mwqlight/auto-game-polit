package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class DifficultyLevelDto {
    private Integer level;
    private String name;
    private Double aiStrength;
    private String description;
}