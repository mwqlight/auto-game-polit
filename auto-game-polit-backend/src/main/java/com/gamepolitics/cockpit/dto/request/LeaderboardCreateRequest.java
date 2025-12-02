package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardCreateRequest {
    private String gameId;
    private String name;
    private String description;
    private String scoringRule; // JSON格式的计分规则
    private String period; // DAILY, WEEKLY, MONTHLY, ALL_TIME
}