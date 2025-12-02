package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class AudioSettingsDto {
    private String backgroundMusic;
    private String moveSounds;
    private String captureSounds;
    private List<String> specialEventSounds;
}