package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardResponse {
    private String leaderboardId;
    private String gameId;
    private String name;
    private String description;
    private String scoringRule; // JSON格式的计分规则
    private String period; // DAILY, WEEKLY, MONTHLY, ALL_TIME
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}