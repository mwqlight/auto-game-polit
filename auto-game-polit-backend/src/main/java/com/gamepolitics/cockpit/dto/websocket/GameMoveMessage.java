package com.gamepolitics.cockpit.dto.websocket;

import lombok.Data;

@Data
public class GameMoveMessage {
    private String gameId;
    private String playerId;
    private String moveType;  // 移动类型 (例如: "MOVE_PIECE", "PLACE_NUMBER", "DIRECTION_CHANGE")
    private Object moveData;  // 移动数据 (根据不同游戏类型会有不同结构)
    private long timestamp;
    
    public GameMoveMessage() {
        this.timestamp = System.currentTimeMillis();
    }
    
    public GameMoveMessage(String gameId, String playerId, String moveType, Object moveData) {
        this.gameId = gameId;
        this.playerId = playerId;
        this.moveType = moveType;
        this.moveData = moveData;
        this.timestamp = System.currentTimeMillis();
    }
}