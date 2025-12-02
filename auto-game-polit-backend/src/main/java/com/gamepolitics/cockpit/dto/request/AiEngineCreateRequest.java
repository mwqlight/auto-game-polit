package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class AiEngineCreateRequest {
    private String engineId;
    private String name;
    private String description;
    private String version;
    private String type;
    private Integer difficultyLevel;
}