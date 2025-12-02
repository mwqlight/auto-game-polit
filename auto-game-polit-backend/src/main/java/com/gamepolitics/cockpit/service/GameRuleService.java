package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.GameRuleCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameRuleResponse;

import java.util.List;

public interface GameRuleService {
    GameRuleResponse createGameRule(GameRuleCreateRequest request);
    GameRuleResponse getGameRuleById(String ruleId);
    GameRuleResponse getActiveRuleByGameId(String gameId);
    List<GameRuleResponse> getAllGameRules();
    void deleteGameRule(String ruleId);
}