package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "player_achievements")
public class PlayerAchievement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_id", nullable = false)
    private String userId;
    
    @Column(name = "achievement_id", nullable = false)
    private String achievementId;
    
    @Column(name = "earned_at")
    private LocalDateTime earnedAt;
    
    @Column(name = "progress")
    private Double progress; // 成就进度 (0.0 - 1.0)
    
    @PrePersist
    protected void onCreate() {
        this.earnedAt = LocalDateTime.now();
    }
}