package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class GameReplayCreateRequest {
    private String sessionId;
    private String gameId;
    private List<String> playerIds;
    private String replayData;
    private Long duration;
    private String winnerId;
}