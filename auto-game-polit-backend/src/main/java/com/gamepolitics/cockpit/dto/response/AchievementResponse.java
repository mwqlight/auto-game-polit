package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchievementResponse {
    private String achievementId;
    private String name;
    private String description;
    private String iconUrl;
    private Integer points;
    private String category;
    private String criteria; // JSON格式的达成条件
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}