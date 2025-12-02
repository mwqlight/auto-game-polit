package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.GameSessionCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.GameSessionResponse;
import com.gamepolitics.cockpit.service.GameSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/game-sessions")
@RequiredArgsConstructor
public class GameSessionController {
    
    private final GameSessionService gameSessionService;
    
    @PostMapping
    public ApiResponse<GameSessionResponse> createGameSession(@RequestBody GameSessionCreateRequest request) {
        GameSessionResponse response = gameSessionService.createGameSession(request);
        return ApiResponse.success("游戏会话创建成功", response);
    }
    
    @GetMapping("/{sessionId}")
    public ApiResponse<GameSessionResponse> getGameSessionById(@PathVariable String sessionId) {
        GameSessionResponse response = gameSessionService.getGameSessionById(sessionId);
        return ApiResponse.success(response);
    }
    
    @PutMapping("/{sessionId}/state")
    public ApiResponse<GameSessionResponse> updateGameState(
            @PathVariable String sessionId, 
            @RequestBody String newState) {
        GameSessionResponse response = gameSessionService.updateGameState(sessionId, newState);
        return ApiResponse.success("游戏状态更新成功", response);
    }
    
    @PutMapping("/{sessionId}/finish")
    public ApiResponse<GameSessionResponse> finishGameSession(
            @PathVariable String sessionId,
            @RequestParam String winnerId) {
        GameSessionResponse response = gameSessionService.finishGameSession(sessionId, winnerId);
        return ApiResponse.success("游戏结束", response);
    }
    
    @GetMapping
    public ApiResponse<List<GameSessionResponse>> getAllGameSessions() {
        List<GameSessionResponse> responses = gameSessionService.getAllGameSessions();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{sessionId}")
    public ApiResponse<Void> deleteGameSession(@PathVariable String sessionId) {
        gameSessionService.deleteGameSession(sessionId);
        return ApiResponse.success("游戏会话删除成功", null);
    }
}