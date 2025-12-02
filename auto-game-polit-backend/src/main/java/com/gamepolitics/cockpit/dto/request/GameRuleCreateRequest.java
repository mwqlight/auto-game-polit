package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class GameRuleCreateRequest {
    private String gameId;
    private String name;
    private String description;
    private String ruleContent;
    private String version;
}