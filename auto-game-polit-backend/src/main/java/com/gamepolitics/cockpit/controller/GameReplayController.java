package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.GameReplayCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.GameReplayResponse;
import com.gamepolitics.cockpit.service.GameReplayService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/game-replays")
@RequiredArgsConstructor
public class GameReplayController {
    
    private final GameReplayService gameReplayService;
    
    @PostMapping
    public ApiResponse<GameReplayResponse> createGameReplay(@RequestBody GameReplayCreateRequest request) {
        GameReplayResponse response = gameReplayService.createGameReplay(request);
        return ApiResponse.success("游戏回放创建成功", response);
    }
    
    @GetMapping("/{replayId}")
    public ApiResponse<GameReplayResponse> getGameReplayById(@PathVariable String replayId) {
        GameReplayResponse response = gameReplayService.getGameReplayById(replayId);
        return ApiResponse.success(response);
    }
    
    @GetMapping("/session/{sessionId}")
    public ApiResponse<GameReplayResponse> getGameReplayBySessionId(@PathVariable String sessionId) {
        GameReplayResponse response = gameReplayService.getGameReplayBySessionId(sessionId);
        return ApiResponse.success(response);
    }
    
    @GetMapping
    public ApiResponse<List<GameReplayResponse>> getAllGameReplays() {
        List<GameReplayResponse> responses = gameReplayService.getAllGameReplays();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{replayId}")
    public ApiResponse<Void> deleteGameReplay(@PathVariable String replayId) {
        gameReplayService.deleteGameReplay(replayId);
        return ApiResponse.success("游戏回放删除成功", null);
    }
}