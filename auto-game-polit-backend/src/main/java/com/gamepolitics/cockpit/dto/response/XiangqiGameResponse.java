package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class XiangqiGameResponse {
    private String gameId;
    private String redPlayerId;
    private String blackPlayerId;
    private String currentFen;
    private String moveHistory;
    private String gameStatus;
    private String currentTurn;
    private String winnerId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime finishedAt;
}