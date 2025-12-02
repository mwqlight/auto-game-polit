package com.gamepolitics.cockpit.dto.websocket;

import lombok.Data;

@Data
public class WebSocketMessage<T> {
    private String type;  // 消息类型: MOVE, CHAT, GAME_STATE, etc.
    private String gameId;  // 游戏ID
    private String playerId;  // 玩家ID
    private T payload;  // 消息负载内容
    private long timestamp;  // 时间戳
    
    public WebSocketMessage() {
        this.timestamp = System.currentTimeMillis();
    }
    
    public WebSocketMessage(String type, String gameId, String playerId, T payload) {
        this.type = type;
        this.gameId = gameId;
        this.playerId = playerId;
        this.payload = payload;
        this.timestamp = System.currentTimeMillis();
    }
    
    // 预定义的消息类型常量
    public static class MessageType {
        public static final String GAME_MOVE = "GAME_MOVE";
        public static final String CHAT_MESSAGE = "CHAT_MESSAGE";
        public static final String GAME_STATE = "GAME_STATE";
        public static final String PLAYER_JOINED = "PLAYER_JOINED";
        public static final String PLAYER_LEFT = "PLAYER_LEFT";
        public static final String GAME_STARTED = "GAME_STARTED";
        public static final String GAME_ENDED = "GAME_ENDED";
        public static final String ERROR = "ERROR";
    }
}