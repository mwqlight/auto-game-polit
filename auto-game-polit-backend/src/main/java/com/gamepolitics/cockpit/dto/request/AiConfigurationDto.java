package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class AiConfigurationDto {
    private String aiId;
    private String name;
    private String personalityType;
    private Map<String, Double> strengthProfile;
    private Map<String, Double> behavioralTraits;
    private VisualIdentityDto visualIdentity;
}