package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ai_battles")
@Data
public class AiBattle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String battleId;

    private String gameId;
    private String playerAiEngineId;
    private String opponentAiEngineId;
    private String status; // WAITING, IN_PROGRESS, COMPLETED, FAILED
    private String result; // WIN, LOSE, DRAW
    private Integer playerScore;
    private Integer opponentScore;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;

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