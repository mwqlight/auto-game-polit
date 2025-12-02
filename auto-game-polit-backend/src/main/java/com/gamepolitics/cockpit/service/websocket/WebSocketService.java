package com.gamepolitics.cockpit.service.websocket;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gamepolitics.cockpit.dto.websocket.WebSocketMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class WebSocketService {
    
    @Autowired
    private GameWebSocketHandler webSocketHandler;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * 向特定游戏的所有玩家发送消息
     */
    public void sendGameMessage(String gameId, WebSocketMessage<?> message) {
        try {
            String jsonMessage = objectMapper.writeValueAsString(message);
            webSocketHandler.broadcastMessageToGame(gameId, jsonMessage, null);
        } catch (JsonProcessingException e) {
            // 记录序列化错误
            e.printStackTrace();
        } catch (IOException e) {
            // 记录发送错误
            e.printStackTrace();
        }
    }
    
    /**
     * 向特定游戏的所有玩家发送游戏状态更新
     */
    public void sendGameStateUpdate(String gameId, Object gameState) {
        WebSocketMessage<Object> message = new WebSocketMessage<>(
            WebSocketMessage.MessageType.GAME_STATE,
            gameId,
            null,
            gameState
        );
        
        sendGameMessage(gameId, message);
    }
    
    /**
     * 向特定游戏的所有玩家发送游戏开始通知
     */
    public void sendGameStarted(String gameId) {
        WebSocketMessage<String> message = new WebSocketMessage<>(
            WebSocketMessage.MessageType.GAME_STARTED,
            gameId,
            null,
            "Game started"
        );
        
        sendGameMessage(gameId, message);
    }
    
    /**
     * 向特定游戏的所有玩家发送游戏结束通知
     */
    public void sendGameEnded(String gameId, String result) {
        WebSocketMessage<String> message = new WebSocketMessage<>(
            WebSocketMessage.MessageType.GAME_ENDED,
            gameId,
            null,
            result
        );
        
        sendGameMessage(gameId, message);
    }
    
    /**
     * 获取当前活跃连接数
     */
    public int getActiveConnections() {
        return webSocketHandler.getActiveSessionsCount();
    }
    
    /**
     * 获取特定游戏的玩家数量
     */
    public int getPlayerCountForGame(String gameId) {
        return webSocketHandler.getPlayerCountForGame(gameId);
    }
}