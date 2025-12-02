package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class AiBattleCreateRequest {
    private String gameId;
    private String playerAiEngineId;
    private String opponentAiEngineId;
}