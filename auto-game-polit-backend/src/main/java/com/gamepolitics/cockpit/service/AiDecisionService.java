package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiDecisionRequest;
import com.gamepolitics.cockpit.dto.response.AiDecisionResponse;

/**
 * AI决策服务接口
 * 
 * 该接口定义了AI决策的核心方法，支持不同类型的游戏和AI策略
 */
public interface AiDecisionService {
    /**
     * 根据当前游戏状态和配置做出决策
     * 
     * @param request 包含游戏状态、AI配置等信息的请求对象
     * @return AI决策结果，包括推荐动作、置信度等信息
     */
    AiDecisionResponse makeDecision(AiDecisionRequest request);
}