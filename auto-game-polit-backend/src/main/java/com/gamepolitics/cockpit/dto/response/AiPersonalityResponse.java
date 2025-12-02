package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AiPersonalityResponse {
    private String personalityId;
    private String name;
    private String description;
    private Integer aggressiveness;
    private Integer defensiveness;
    private Integer riskTaking;
    private Integer planning;
    private Integer reactionSpeed;
    private LocalDateTime createdAt;
}