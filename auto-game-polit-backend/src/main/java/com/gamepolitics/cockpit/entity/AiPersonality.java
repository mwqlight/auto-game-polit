package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_personalities")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AiPersonality {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "personality_id", unique = true, nullable = false)
    private String personalityId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    // 攻击性 (0-100)
    @Column(name = "aggressiveness", nullable = false)
    private Integer aggressiveness;
    
    // 防御性 (0-100)
    @Column(name = "defensiveness", nullable = false)
    private Integer defensiveness;
    
    // 冒险性 (0-100)
    @Column(name = "risk_taking", nullable = false)
    private Integer riskTaking;
    
    // 计划性 (0-100)
    @Column(name = "planning", nullable = false)
    private Integer planning;
    
    // 反应速度 (0-100)
    @Column(name = "reaction_speed", nullable = false)
    private Integer reactionSpeed;
    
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