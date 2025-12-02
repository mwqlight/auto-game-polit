package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class GameSessionCreateRequest {
    private String gameId;
    private List<String> playerIds;
}