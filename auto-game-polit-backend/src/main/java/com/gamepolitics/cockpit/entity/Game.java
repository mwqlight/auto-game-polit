package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "games")
@Data
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String gameId;

    private String name;
    private String description;
    private String category;

    @ElementCollection
    private List<String> tags;

    private Integer minPlayers;
    private Integer maxPlayers;
    private String estimatedDuration;
    private String status;
    
    // 新增的游戏属性
    private String difficulty; // 难度等级
    private Double rating; // 评分
    private Integer playCount; // 游玩次数
    private String thumbnailUrl; // 缩略图URL

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (playCount == null) playCount = 0;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}