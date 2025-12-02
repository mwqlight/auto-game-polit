package com.gamepolitics.cockpit.service;

import com.fasterxml.jackson.databind.JsonNode;

public interface RuleExecutor {
    /**
     * 执行游戏规则
     * @param gameState 当前游戏状态
     * @param action 玩家动作
     * @param rules 规则内容
     * @return 执行后的游戏状态
     */
    JsonNode executeRule(JsonNode gameState, JsonNode action, String rules);
    
    /**
     * 验证动作是否合法
     * @param gameState 当前游戏状态
     * @param action 玩家动作
     * @param rules 规则内容
     * @return 是否合法
     */
    boolean validateAction(JsonNode gameState, JsonNode action, String rules);
}