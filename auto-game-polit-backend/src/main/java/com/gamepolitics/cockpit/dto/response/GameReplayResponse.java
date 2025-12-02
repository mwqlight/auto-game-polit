package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GameReplayResponse {
    private String replayId;
    private String sessionId;
    private String gameId;
    private List<String> playerIds;
    private String replayData;
    private Long duration;
    private String winnerId;
    private LocalDateTime createdAt;
}