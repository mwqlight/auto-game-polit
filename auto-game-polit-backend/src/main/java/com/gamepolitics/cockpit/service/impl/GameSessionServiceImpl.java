package com.gamepolitics.cockpit.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gamepolitics.cockpit.dto.request.GameSessionCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameSessionResponse;
import com.gamepolitics.cockpit.entity.GameSession;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.GameSessionRepository;
import com.gamepolitics.cockpit.service.GameSessionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class GameSessionServiceImpl implements GameSessionService {
    
    private final GameSessionRepository gameSessionRepository;
    private final ObjectMapper objectMapper;
    
    @Override
    public GameSessionResponse createGameSession(GameSessionCreateRequest request) {
        try {
            GameSession gameSession = new GameSession();
            gameSession.setSessionId(UUID.randomUUID().toString());
            gameSession.setGameId(request.getGameId());
            gameSession.setPlayerIds(objectMapper.writeValueAsString(request.getPlayerIds()));
            gameSession.setStatus("CREATED");
            
            GameSession savedSession = gameSessionRepository.save(gameSession);
            return convertToResponse(savedSession);
        } catch (JsonProcessingException e) {
            log.error("Error processing player IDs: {}", e.getMessage(), e);
            throw new BusinessException("创建游戏会话失败");
        }
    }
    
    @Override
    public GameSessionResponse getGameSessionById(String sessionId) {
        GameSession gameSession = gameSessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new BusinessException("游戏会话不存在"));
        return convertToResponse(gameSession);
    }
    
    @Override
    public GameSessionResponse updateGameState(String sessionId, String newState) {
        GameSession gameSession = gameSessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new BusinessException("游戏会话不存在"));
        
        gameSession.setCurrentState(newState);
        gameSession.setStatus("IN_PROGRESS");
        gameSession.setUpdatedAt(LocalDateTime.now());
        
        GameSession updatedSession = gameSessionRepository.save(gameSession);
        return convertToResponse(updatedSession);
    }
    
    @Override
    public GameSessionResponse finishGameSession(String sessionId, String winnerId) {
        GameSession gameSession = gameSessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new BusinessException("游戏会话不存在"));
        
        gameSession.setStatus("FINISHED");
        gameSession.setWinnerId(winnerId);
        gameSession.setFinishedAt(LocalDateTime.now());
        gameSession.setUpdatedAt(LocalDateTime.now());
        
        GameSession updatedSession = gameSessionRepository.save(gameSession);
        return convertToResponse(updatedSession);
    }
    
    @Override
    public List<GameSessionResponse> getAllGameSessions() {
        return gameSessionRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteGameSession(String sessionId) {
        GameSession gameSession = gameSessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new BusinessException("游戏会话不存在"));
        gameSessionRepository.delete(gameSession);
    }
    
    private GameSessionResponse convertToResponse(GameSession gameSession) {
        GameSessionResponse response = new GameSessionResponse();
        response.setSessionId(gameSession.getSessionId());
        response.setGameId(gameSession.getGameId());
        response.setStatus(gameSession.getStatus());
        response.setCurrentState(gameSession.getCurrentState());
        response.setWinnerId(gameSession.getWinnerId());
        response.setCreatedAt(gameSession.getCreatedAt());
        response.setUpdatedAt(gameSession.getUpdatedAt());
        response.setFinishedAt(gameSession.getFinishedAt());
        
        try {
            if (gameSession.getPlayerIds() != null) {
                List<String> playerIds = objectMapper.readValue(
                    gameSession.getPlayerIds(), 
                    objectMapper.getTypeFactory().constructCollectionType(List.class, String.class)
                );
                response.setPlayerIds(playerIds);
            }
        } catch (JsonProcessingException e) {
            log.error("Error parsing player IDs: {}", e.getMessage(), e);
        }
        
        return response;
    }
}