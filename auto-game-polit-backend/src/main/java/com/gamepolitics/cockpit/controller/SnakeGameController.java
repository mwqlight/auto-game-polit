package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.SnakeGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.SnakeGameResponse;
import com.gamepolitics.cockpit.service.SnakeGameService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/snake-games")
@RequiredArgsConstructor
public class SnakeGameController {
    
    private final SnakeGameService snakeGameService;
    
    @PostMapping
    public ApiResponse<SnakeGameResponse> createSnakeGame(@RequestBody SnakeGameCreateRequest request) {
        SnakeGameResponse response = snakeGameService.createSnakeGame(request);
        return ApiResponse.success("贪吃蛇游戏创建成功", response);
    }
    
    @GetMapping("/{gameId}")
    public ApiResponse<SnakeGameResponse> getSnakeGameById(@PathVariable String gameId) {
        SnakeGameResponse response = snakeGameService.getSnakeGameById(gameId);
        return ApiResponse.success(response);
    }
    
    @PostMapping("/{gameId}/direction")
    public ApiResponse<SnakeGameResponse> changeDirection(
            @PathVariable String gameId,
            @RequestParam String direction) {
        SnakeGameResponse response = snakeGameService.changeDirection(gameId, direction);
        return ApiResponse.success("方向更改成功", response);
    }
    
    @PostMapping("/{gameId}/move")
    public ApiResponse<SnakeGameResponse> moveSnake(@PathVariable String gameId) {
        SnakeGameResponse response = snakeGameService.moveSnake(gameId);
        return ApiResponse.success("移动成功", response);
    }
    
    @PostMapping("/{gameId}/pause")
    public ApiResponse<SnakeGameResponse> pauseGame(@PathVariable String gameId) {
        SnakeGameResponse response = snakeGameService.pauseGame(gameId);
        return ApiResponse.success("游戏暂停成功", response);
    }
    
    @PostMapping("/{gameId}/resume")
    public ApiResponse<SnakeGameResponse> resumeGame(@PathVariable String gameId) {
        SnakeGameResponse response = snakeGameService.resumeGame(gameId);
        return ApiResponse.success("游戏恢复成功", response);
    }
    
    @PostMapping("/{gameId}/finish")
    public ApiResponse<SnakeGameResponse> finishGame(@PathVariable String gameId) {
        SnakeGameResponse response = snakeGameService.finishGame(gameId);
        return ApiResponse.success("游戏结束成功", response);
    }
    
    @GetMapping
    public ApiResponse<List<SnakeGameResponse>> getAllSnakeGames() {
        List<SnakeGameResponse> responses = snakeGameService.getAllSnakeGames();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{gameId}")
    public ApiResponse<Void> deleteSnakeGame(@PathVariable String gameId) {
        snakeGameService.deleteSnakeGame(gameId);
        return ApiResponse.success("贪吃蛇游戏删除成功", null);
    }
}