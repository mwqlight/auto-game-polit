package com.gamepolitics.cockpit.service.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gamepolitics.cockpit.dto.websocket.WebSocketMessage;
import com.gamepolitics.cockpit.dto.websocket.GameMoveMessage;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class GameWebSocketHandler extends TextWebSocketHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GameWebSocketHandler.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    // 存储所有活跃的WebSocket会话
    private final ConcurrentHashMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    
    // 存储会话与游戏的映射关系
    private final ConcurrentHashMap<String, String> sessionGameMapping = new ConcurrentHashMap<>();
    
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.put(session.getId(), session);
        logger.info("WebSocket connection established: {}", session.getId());
        
        // 发送连接确认消息
        WebSocketMessage<String> response = new WebSocketMessage<>(
            "CONNECTION_ESTABLISHED", 
            null, 
            null, 
            session.getId()
        );
        session.sendMessage(new TextMessage(objectMapper.writeValueAsString(response)));
    }
    
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        logger.info("Received message from session {}: {}", session.getId(), payload);
        
        // 处理不同类型的消息
        handleMessage(session, payload);
    }
    
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        // 从游戏映射中移除
        sessionGameMapping.remove(session.getId());
        sessions.remove(session.getId());
        logger.info("WebSocket connection closed: {} with status: {}", session.getId(), status);
    }
    
    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        logger.error("WebSocket transport error for session: {}", session.getId(), exception);
        sessionGameMapping.remove(session.getId());
        sessions.remove(session.getId());
    }
    
    /**
     * 处理接收到的消息
     */
    private void handleMessage(WebSocketSession session, String message) throws IOException {
        try {
            // 尝试解析为WebSocketMessage
            WebSocketMessage<?> wsMessage = objectMapper.readValue(message, WebSocketMessage.class);
            
            switch (wsMessage.getType()) {
                case "JOIN_GAME":
                    handleJoinGame(session, wsMessage);
                    break;
                case "GAME_MOVE":
                    handleGameMove(session, wsMessage);
                    break;
                case "CHAT_MESSAGE":
                    handleChatMessage(session, wsMessage);
                    break;
                default:
                    // 未知消息类型，回显
                    session.sendMessage(new TextMessage("{\"type\": \"unknown_message\", \"received\": " + message + "}"));
                    break;
            }
        } catch (Exception e) {
            logger.error("Error parsing WebSocket message: {}", message, e);
            WebSocketMessage<String> errorMsg = new WebSocketMessage<>(
                WebSocketMessage.MessageType.ERROR,
                null,
                null,
                "Invalid message format"
            );
            session.sendMessage(new TextMessage(objectMapper.writeValueAsString(errorMsg)));
        }
    }
    
    /**
     * 处理加入游戏请求
     */
    private void handleJoinGame(WebSocketSession session, WebSocketMessage<?> message) throws IOException {
        String gameId = (String) message.getGameId();
        if (gameId != null) {
            sessionGameMapping.put(session.getId(), gameId);
            
            // 通知其他玩家有新玩家加入
            WebSocketMessage<String> joinMessage = new WebSocketMessage<>(
                WebSocketMessage.MessageType.PLAYER_JOINED,
                gameId,
                message.getPlayerId(),
                "Player joined the game"
            );
            
            broadcastMessageToGame(gameId, objectMapper.writeValueAsString(joinMessage), session.getId());
        }
    }
    
    /**
     * 处理游戏移动消息
     */
    private void handleGameMove(WebSocketSession session, WebSocketMessage<?> message) throws IOException {
        String gameId = message.getGameId();
        if (gameId != null) {
            // 广播移动消息给游戏中的其他玩家
            broadcastMessageToGame(gameId, objectMapper.writeValueAsString(message), session.getId());
        }
    }
    
    /**
     * 处理聊天消息
     */
    private void handleChatMessage(WebSocketSession session, WebSocketMessage<?> message) throws IOException {
        String gameId = message.getGameId();
        if (gameId != null) {
            // 广播聊天消息给游戏中的所有玩家
            broadcastMessageToGame(gameId, objectMapper.writeValueAsString(message), null);
        }
    }
    
    /**
     * 向特定会话发送消息
     */
    public void sendMessageToSession(String sessionId, String message) throws IOException {
        WebSocketSession session = sessions.get(sessionId);
        if (session != null && session.isOpen()) {
            session.sendMessage(new TextMessage(message));
        }
    }
    
    /**
     * 向特定游戏的所有玩家广播消息
     */
    public void broadcastMessageToGame(String gameId, String message, String excludeSessionId) throws IOException {
        for (String sessionId : sessionGameMapping.keySet()) {
            if (gameId.equals(sessionGameMapping.get(sessionId))) {
                if (excludeSessionId == null || !excludeSessionId.equals(sessionId)) {
                    sendMessageToSession(sessionId, message);
                }
            }
        }
    }
    
    /**
     * 向所有连接的会话广播消息
     */
    public void broadcastMessage(String message) throws IOException {
        for (WebSocketSession session : sessions.values()) {
            if (session.isOpen()) {
                session.sendMessage(new TextMessage(message));
            }
        }
    }
    
    /**
     * 获取当前活跃会话数量
     */
    public int getActiveSessionsCount() {
        return sessions.size();
    }
    
    /**
     * 获取特定游戏的玩家数量
     */
    public int getPlayerCountForGame(String gameId) {
        return (int) sessionGameMapping.values().stream()
            .filter(id -> id.equals(gameId))
            .count();
    }
}