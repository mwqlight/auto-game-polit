package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class AiPersonalityCreateRequest {
    private String name;
    private String description;
    private Integer aggressiveness;
    private Integer defensiveness;
    private Integer riskTaking;
    private Integer planning;
    private Integer reactionSpeed;
}