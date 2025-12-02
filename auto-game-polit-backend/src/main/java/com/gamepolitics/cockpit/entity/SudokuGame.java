package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "sudoku_games")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SudokuGame {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "game_id", unique = true, nullable = false)
    private String gameId;
    
    @Column(name = "player_id", nullable = false)
    private String playerId;
    
    @Column(name = "initial_puzzle", columnDefinition = "TEXT", nullable = false)
    private String initialPuzzle; // JSON格式存储初始数独题目
    
    @Column(name = "current_state", columnDefinition = "TEXT", nullable = false)
    private String currentState; // JSON格式存储当前状态
    
    @Column(name = "solution", columnDefinition = "TEXT", nullable = false)
    private String solution; // JSON格式存储答案
    
    @Column(name = "difficulty_level", nullable = false)
    private String difficultyLevel; // EASY, MEDIUM, HARD, EXPERT
    
    @Column(name = "game_status", nullable = false)
    private String gameStatus; // CREATED, IN_PROGRESS, PAUSED, COMPLETED, FAILED
    
    @Column(name = "elapsed_time")
    private Long elapsedTime; // 已用时间（秒）
    
    @Column(name = "hints_used")
    private Integer hintsUsed = 0; // 使用的提示次数
    
    @Column(name = "mistakes_made")
    private Integer mistakesMade = 0; // 犯错次数
    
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