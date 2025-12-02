package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_replays")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameReplay {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "replay_id", unique = true, nullable = false)
    private String replayId;
    
    @Column(name = "session_id", nullable = false)
    private String sessionId;
    
    @Column(name = "game_id", nullable = false)
    private String gameId;
    
    @Column(name = "player_ids", columnDefinition = "TEXT", nullable = false)
    private String playerIds; // JSON格式存储玩家ID列表
    
    @Column(name = "replay_data", columnDefinition = "LONGTEXT", nullable = false)
    private String replayData; // JSON格式存储回放数据
    
    @Column(name = "duration")
    private Long duration; // 游戏时长（秒）
    
    @Column(name = "winner_id")
    private String winnerId;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}