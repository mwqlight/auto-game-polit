package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class AiDifficultySettingCreateRequest {
    private String gameId;
    private Integer level;
    private String name;
    private String description;
    private Integer thinkingTimeMs;
    private Integer errorRate;
    private Integer strategyDepth;
    private Integer resourceManagement;
}