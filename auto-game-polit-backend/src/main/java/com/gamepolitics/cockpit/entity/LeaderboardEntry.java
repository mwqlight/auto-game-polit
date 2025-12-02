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
@Table(name = "leaderboard_entries", 
       uniqueConstraints = {@UniqueConstraint(columnNames = {"leaderboard_id", "user_id"})})
public class LeaderboardEntry {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "leaderboard_id", nullable = false)
    private String leaderboardId;
    
    @Column(name = "user_id", nullable = false)
    private String userId;
    
    @Column(name = "username")
    private String username;
    
    @Column(name = "score")
    private Double score;
    
    @Column(name = "rank")
    private Integer rank;
    
    @Column(name = "metadata") // JSON格式的额外信息
    private String metadata;
    
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
    
    @PrePersist
    protected void onCreate() {
        this.lastUpdated = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.lastUpdated = LocalDateTime.now();
    }
}