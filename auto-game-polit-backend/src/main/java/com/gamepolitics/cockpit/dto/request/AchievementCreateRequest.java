package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchievementCreateRequest {
    private String name;
    private String description;
    private String iconUrl;
    private Integer points;
    private String category;
    private String criteria; // JSON格式的达成条件
}