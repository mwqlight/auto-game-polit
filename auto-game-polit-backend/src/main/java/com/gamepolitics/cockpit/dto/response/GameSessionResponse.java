package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GameSessionResponse {
    private String sessionId;
    private String gameId;
    private List<String> playerIds;
    private String currentState;
    private String status;
    private String winnerId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime finishedAt;
}