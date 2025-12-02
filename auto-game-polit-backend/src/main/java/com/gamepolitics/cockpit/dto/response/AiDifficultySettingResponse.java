package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AiDifficultySettingResponse {
    private String difficultyId;
    private String gameId;
    private Integer level;
    private String name;
    private String description;
    private Integer thinkingTimeMs;
    private Integer errorRate;
    private Integer strategyDepth;
    private Integer resourceManagement;
    private LocalDateTime createdAt;
}