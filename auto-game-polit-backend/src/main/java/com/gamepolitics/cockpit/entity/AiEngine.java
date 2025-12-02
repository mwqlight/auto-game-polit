package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_engines")
@Data
public class AiEngine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String engineId;

    private String name;
    private String description;
    private String version;
    private String type; // RULE_BASED, ML_BASED, DEEP_LEARNING
    private Integer difficultyLevel;
    private String status; // ACTIVE, INACTIVE, MAINTENANCE

    private LocalDateTime createdAt;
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