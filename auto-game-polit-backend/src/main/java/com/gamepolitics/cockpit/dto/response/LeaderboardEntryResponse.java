package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardEntryResponse {
    private String leaderboardId;
    private String userId;
    private String username;
    private Double score;
    private Integer rank;
    private String metadata; // JSON格式的额外信息
    private LocalDateTime lastUpdated;
}