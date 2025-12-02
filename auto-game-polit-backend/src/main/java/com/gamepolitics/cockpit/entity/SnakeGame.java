package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "snake_games")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SnakeGame {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "game_id", unique = true, nullable = false)
    private String gameId;
    
    @Column(name = "player_id", nullable = false)
    private String playerId;
    
    @Column(name = "board_width", nullable = false)
    private Integer boardWidth;
    
    @Column(name = "board_height", nullable = false)
    private Integer boardHeight;
    
    @Column(name = "snake_body", columnDefinition = "TEXT", nullable = false)
    private String snakeBody; // JSON格式存储蛇身坐标数组 [[x1,y1],[x2,y2],...]
    
    @Column(name = "food_position", columnDefinition = "TEXT", nullable = false)
    private String foodPosition; // JSON格式存储食物坐标 [x,y]
    
    @Column(name = "direction", nullable = false)
    private String direction; // UP, DOWN, LEFT, RIGHT
    
    @Column(name = "score", nullable = false)
    private Integer score = 0;
    
    @Column(name = "speed", nullable = false)
    private Integer speed = 1; // 移动速度等级
    
    @Column(name = "game_status", nullable = false)
    private String gameStatus; // CREATED, IN_PROGRESS, PAUSED, GAME_OVER
    
    @Column(name = "elapsed_time")
    private Long elapsedTime; // 已用时间（秒）
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    @Column(name = "finished_at")
    private LocalDateTime finishedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (gameStatus == null) {
            gameStatus = "CREATED";
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}