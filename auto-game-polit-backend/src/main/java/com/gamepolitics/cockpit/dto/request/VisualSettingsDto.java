package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class VisualSettingsDto {
    private String boardTheme;
    private String pieceStyle;
    private String environment;
    private List<String> specialEffects;
    private List<String> cameraAngles;
}