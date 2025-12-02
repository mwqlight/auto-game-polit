package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GameResponse {
    private String gameId;
    private String name;
    private String description;
    private String category;
    private List<String> tags;
    private Integer minPlayers;
    private Integer maxPlayers;
    private String estimatedDuration;
    private String status;
    private String difficulty; // 难度等级
    private Double rating; // 评分
    private Integer playCount; // 游玩次数
    private String thumbnailUrl; // 缩略图URL
    private LocalDateTime createdAt;
}