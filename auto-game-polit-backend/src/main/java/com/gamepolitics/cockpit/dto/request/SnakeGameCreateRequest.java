package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class SnakeGameCreateRequest {
    private String playerId;
    private Integer boardWidth = 20; // 默认20x20的游戏面板
    private Integer boardHeight = 20;
}