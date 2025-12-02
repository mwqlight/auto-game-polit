package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AiEngineResponse {
    private String engineId;
    private String name;
    private String description;
    private String version;
    private String type;
    private Integer difficultyLevel;
    private String status;
    private LocalDateTime createdAt;
}