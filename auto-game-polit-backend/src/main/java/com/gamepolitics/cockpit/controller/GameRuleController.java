package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.GameRuleCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.GameRuleResponse;
import com.gamepolitics.cockpit.service.GameRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/game-rules")
@RequiredArgsConstructor
public class GameRuleController {
    
    private final GameRuleService gameRuleService;
    
    @PostMapping
    public ApiResponse<GameRuleResponse> createGameRule(@RequestBody GameRuleCreateRequest request) {
        GameRuleResponse response = gameRuleService.createGameRule(request);
        return ApiResponse.success("游戏规则创建成功", response);
    }
    
    @GetMapping("/{ruleId}")
    public ApiResponse<GameRuleResponse> getGameRuleById(@PathVariable String ruleId) {
        GameRuleResponse response = gameRuleService.getGameRuleById(ruleId);
        return ApiResponse.success(response);
    }
    
    @GetMapping("/game/{gameId}")
    public ApiResponse<GameRuleResponse> getActiveRuleByGameId(@PathVariable String gameId) {
        GameRuleResponse response = gameRuleService.getActiveRuleByGameId(gameId);
        return ApiResponse.success(response);
    }
    
    @GetMapping
    public ApiResponse<List<GameRuleResponse>> getAllGameRules() {
        List<GameRuleResponse> responses = gameRuleService.getAllGameRules();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{ruleId}")
    public ApiResponse<Void> deleteGameRule(@PathVariable String ruleId) {
        gameRuleService.deleteGameRule(ruleId);
        return ApiResponse.success("游戏规则删除成功", null);
    }
}