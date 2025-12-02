package com.gamepolitics.cockpit.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "xiangqi_games")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class XiangqiGame {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "game_id", unique = true, nullable = false)
    private String gameId;
    
    @Column(name = "red_player_id", nullable = false)
    private String redPlayerId;
    
    @Column(name = "black_player_id", nullable = false)
    private String blackPlayerId;
    
    @Column(name = "current_fen", columnDefinition = "TEXT", nullable = false)
    private String currentFen; // Forsyth-Edwards Notation for Chinese Chess
    
    @Column(name = "move_history", columnDefinition = "TEXT")
    private String moveHistory; // JSON格式存储移动历史
    
    @Column(name = "game_status", nullable = false)
    private String gameStatus; // ACTIVE, CHECK, CHECKMATE, STALEMATE, RESIGNED, DRAW
    
    @Column(name = "current_turn", nullable = false)
    private String currentTurn; // RED or BLACK
    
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
        if (currentFen == null) {
            // 初始化中国象棋起始局面FEN
            currentFen = "rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR w";
        }
        if (currentTurn == null) {
            currentTurn = "RED";
        }
        if (gameStatus == null) {
            gameStatus = "ACTIVE";
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}