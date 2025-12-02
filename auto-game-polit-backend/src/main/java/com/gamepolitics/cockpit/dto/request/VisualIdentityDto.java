package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class VisualIdentityDto {
    private String characterModel;
    private String primaryColor;
    private List<String> emotionAnimations;
}