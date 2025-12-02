package com.gamepolitics.cockpit.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gamepolitics.cockpit.dto.request.GameReplayCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameReplayResponse;
import com.gamepolitics.cockpit.entity.GameReplay;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.GameReplayRepository;
import com.gamepolitics.cockpit.service.GameReplayService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class GameReplayServiceImpl implements GameReplayService {
    
    private final GameReplayRepository gameReplayRepository;
    private final ObjectMapper objectMapper;
    
    @Override
    public GameReplayResponse createGameReplay(GameReplayCreateRequest request) {
        try {
            // 检查是否已存在该会话的回放
            if (gameReplayRepository.findBySessionId(request.getSessionId()).isPresent()) {
                throw new BusinessException("该游戏会话的回放已存在");
            }
            
            GameReplay gameReplay = new GameReplay();
            gameReplay.setReplayId(UUID.randomUUID().toString());
            gameReplay.setSessionId(request.getSessionId());
            gameReplay.setGameId(request.getGameId());
            gameReplay.setPlayerIds(objectMapper.writeValueAsString(request.getPlayerIds()));
            gameReplay.setReplayData(request.getReplayData());
            gameReplay.setDuration(request.getDuration());
            gameReplay.setWinnerId(request.getWinnerId());
            
            GameReplay savedReplay = gameReplayRepository.save(gameReplay);
            return convertToResponse(savedReplay);
        } catch (JsonProcessingException e) {
            log.error("Error processing player IDs: {}", e.getMessage(), e);
            throw new BusinessException("创建游戏回放失败");
        }
    }
    
    @Override
    public GameReplayResponse getGameReplayById(String replayId) {
        GameReplay gameReplay = gameReplayRepository.findByReplayId(replayId)
                .orElseThrow(() -> new BusinessException("游戏回放不存在"));
        return convertToResponse(gameReplay);
    }
    
    @Override
    public GameReplayResponse getGameReplayBySessionId(String sessionId) {
        GameReplay gameReplay = gameReplayRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new BusinessException("游戏回放不存在"));
        return convertToResponse(gameReplay);
    }
    
    @Override
    public List<GameReplayResponse> getAllGameReplays() {
        return gameReplayRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteGameReplay(String replayId) {
        GameReplay gameReplay = gameReplayRepository.findByReplayId(replayId)
                .orElseThrow(() -> new BusinessException("游戏回放不存在"));
        gameReplayRepository.delete(gameReplay);
    }
    
    private GameReplayResponse convertToResponse(GameReplay gameReplay) {
        GameReplayResponse response = new GameReplayResponse();
        response.setReplayId(gameReplay.getReplayId());
        response.setSessionId(gameReplay.getSessionId());
        response.setGameId(gameReplay.getGameId());
        response.setReplayData(gameReplay.getReplayData());
        response.setDuration(gameReplay.getDuration());
        response.setWinnerId(gameReplay.getWinnerId());
        response.setCreatedAt(gameReplay.getCreatedAt());
        
        try {
            if (gameReplay.getPlayerIds() != null) {
                List<String> playerIds = objectMapper.readValue(
                    gameReplay.getPlayerIds(), 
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