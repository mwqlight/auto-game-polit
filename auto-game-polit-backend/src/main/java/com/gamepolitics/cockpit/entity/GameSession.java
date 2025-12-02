package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameSession {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "session_id", unique = true, nullable = false)
    private String sessionId;
    
    @Column(name = "game_id", nullable = false)
    private String gameId;
    
    @Column(name = "player_ids", columnDefinition = "TEXT", nullable = false)
    private String playerIds; // JSON格式存储玩家ID列表
    
    @Column(name = "current_state", columnDefinition = "TEXT")
    private String currentState; // JSON格式存储当前游戏状态
    
    @Column(name = "status", nullable = false)
    private String status; // CREATED, IN_PROGRESS, PAUSED, FINISHED, CANCELLED
    
    @Column(name = "winner_id")
    private String winnerId;
    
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
        if (status == null) {
            status = "CREATED";
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}