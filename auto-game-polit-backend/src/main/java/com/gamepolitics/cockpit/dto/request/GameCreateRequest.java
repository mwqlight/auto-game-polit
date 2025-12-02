package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class GameCreateRequest {
    private String gameId;
    private String name;
    private String description;
    private String category;
    private List<String> tags;
    private Integer minPlayers;
    private Integer maxPlayers;
    private String estimatedDuration;
    private String difficulty; // 难度等级
    private Double rating; // 评分
    private Integer playCount; // 游玩次数
    private String thumbnailUrl; // 缩略图URL
    private List<DifficultyLevelDto> difficultyLevels;
    private RuleDefinitionsDto ruleDefinitions;
    private List<AiConfigurationDto> aiConfigurations;
    private VisualSettingsDto visualSettings;
    private AudioSettingsDto audioSettings;
}