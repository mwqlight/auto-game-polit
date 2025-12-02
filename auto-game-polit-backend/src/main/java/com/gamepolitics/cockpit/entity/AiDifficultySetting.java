package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_difficulty_settings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AiDifficultySetting {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "difficulty_id", unique = true, nullable = false)
    private String difficultyId;
    
    @Column(name = "game_id", nullable = false)
    private String gameId;
    
    @Column(name = "level", nullable = false)
    private Integer level;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    // 思考时间（毫秒）
    @Column(name = "thinking_time_ms", nullable = false)
    private Integer thinkingTimeMs;
    
    // 错误率 (0-100)
    @Column(name = "error_rate", nullable = false)
    private Integer errorRate;
    
    // 策略深度
    @Column(name = "strategy_depth", nullable = false)
    private Integer strategyDepth;
    
    // 资源管理能力 (0-100)
    @Column(name = "resource_management", nullable = false)
    private Integer resourceManagement;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}