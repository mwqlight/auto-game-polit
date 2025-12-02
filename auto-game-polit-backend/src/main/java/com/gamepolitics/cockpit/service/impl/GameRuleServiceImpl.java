package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.GameRuleCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameRuleResponse;
import com.gamepolitics.cockpit.entity.GameRule;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.GameRuleRepository;
import com.gamepolitics.cockpit.service.GameRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GameRuleServiceImpl implements GameRuleService {
    
    private final GameRuleRepository gameRuleRepository;
    
    @Override
    public GameRuleResponse createGameRule(GameRuleCreateRequest request) {
        // 检查是否已存在相同游戏的激活规则
        if (gameRuleRepository.findByGameIdAndIsActiveTrue(request.getGameId()).isPresent()) {
            throw new BusinessException("该游戏已存在激活的规则");
        }
        
        GameRule gameRule = new GameRule();
        gameRule.setRuleId(UUID.randomUUID().toString());
        gameRule.setGameId(request.getGameId());
        gameRule.setName(request.getName());
        gameRule.setDescription(request.getDescription());
        gameRule.setRuleContent(request.getRuleContent());
        gameRule.setVersion(request.getVersion());
        gameRule.setIsActive(true);
        
        GameRule savedRule = gameRuleRepository.save(gameRule);
        return convertToResponse(savedRule);
    }
    
    @Override
    public GameRuleResponse getGameRuleById(String ruleId) {
        GameRule gameRule = gameRuleRepository.findByRuleId(ruleId)
                .orElseThrow(() -> new BusinessException("规则不存在"));
        return convertToResponse(gameRule);
    }
    
    @Override
    public GameRuleResponse getActiveRuleByGameId(String gameId) {
        GameRule gameRule = gameRuleRepository.findByGameIdAndIsActiveTrue(gameId)
                .orElseThrow(() -> new BusinessException("该游戏没有激活的规则"));
        return convertToResponse(gameRule);
    }
    
    @Override
    public List<GameRuleResponse> getAllGameRules() {
        return gameRuleRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteGameRule(String ruleId) {
        GameRule gameRule = gameRuleRepository.findByRuleId(ruleId)
                .orElseThrow(() -> new BusinessException("规则不存在"));
        gameRuleRepository.delete(gameRule);
    }
    
    private GameRuleResponse convertToResponse(GameRule gameRule) {
        GameRuleResponse response = new GameRuleResponse();
        response.setRuleId(gameRule.getRuleId());
        response.setGameId(gameRule.getGameId());
        response.setName(gameRule.getName());
        response.setDescription(gameRule.getDescription());
        response.setRuleContent(gameRule.getRuleContent());
        response.setVersion(gameRule.getVersion());
        response.setIsActive(gameRule.getIsActive());
        response.setCreatedAt(gameRule.getCreatedAt());
        response.setUpdatedAt(gameRule.getUpdatedAt());
        return response;
    }
}