package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SnakeGameResponse {
    private String gameId;
    private String playerId;
    private Integer boardWidth;
    private Integer boardHeight;
    private String snakeBody; // JSON格式存储蛇身坐标数组 [[x1,y1],[x2,y2],...]
    private String foodPosition; // JSON格式存储食物坐标 [x,y]
    private String direction; // UP, DOWN, LEFT, RIGHT
    private Integer score;
    private Integer speed; // 移动速度等级
    private String gameStatus; // CREATED, IN_PROGRESS, PAUSED, GAME_OVER
    private Long elapsedTime; // 已用时间（秒）
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime finishedAt;
}