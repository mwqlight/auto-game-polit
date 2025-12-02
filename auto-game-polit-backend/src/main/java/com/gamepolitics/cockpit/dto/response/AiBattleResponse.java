package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AiBattleResponse {
    private String battleId;
    private String gameId;
    private String playerAiEngineId;
    private String opponentAiEngineId;
    private String status;
    private String result;
    private Integer playerScore;
    private Integer opponentScore;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}