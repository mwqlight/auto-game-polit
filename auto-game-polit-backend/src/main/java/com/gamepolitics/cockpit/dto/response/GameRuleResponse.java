package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GameRuleResponse {
    private String ruleId;
    private String gameId;
    private String name;
    private String description;
    private String ruleContent;
    private String version;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}