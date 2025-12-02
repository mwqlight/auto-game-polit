package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.AiDecisionRequest;
import com.gamepolitics.cockpit.dto.response.AiDecisionResponse;
import com.gamepolitics.cockpit.entity.AiPersonality;
import com.gamepolitics.cockpit.entity.AiDifficultySetting;
import com.gamepolitics.cockpit.repository.AiPersonalityRepository;
import com.gamepolitics.cockpit.repository.AiDifficultySettingRepository;
import com.gamepolitics.cockpit.service.AiDecisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AiDecisionEngineServiceImpl implements AiDecisionService {
    
    private final BaseRuleBasedAiDecisionService ruleBasedAiDecisionService;
    private final MachineLearningAiDecisionService mlBasedAiDecisionService;
    private final AiPersonalityRepository aiPersonalityRepository;
    private final AiDifficultySettingRepository aiDifficultySettingRepository;
    
    @Override
    public AiDecisionResponse makeDecision(AiDecisionRequest request) {
        // 获取AI人格特征（如果指定了personalityId）
        AiPersonality aiPersonality = null;
        if (request.getContext() != null && request.getContext().containsKey("personalityId")) {
            String personalityId = (String) request.getContext().get("personalityId");
            Optional<AiPersonality> personalityOpt = aiPersonalityRepository.findByPersonalityId(personalityId);
            if (personalityOpt.isPresent()) {
                aiPersonality = personalityOpt.get();
            }
        }
        
        // 获取难度设置
        AiDifficultySetting difficultySetting = null;
        Optional<AiDifficultySetting> difficultyOpt = aiDifficultySettingRepository
                .findByGameIdAndLevel(request.getGameId(), request.getDifficultyLevel());
        if (difficultyOpt.isPresent()) {
            difficultySetting = difficultyOpt.get();
        }
        
        // 根据AI引擎类型选择决策服务
        AiDecisionResponse response;
        switch (request.getAiEngineType()) {
            case "ML_BASED":
                response = mlBasedAiDecisionService.makeDecision(request);
                break;
            case "RULE_BASED":
            default:
                response = ruleBasedAiDecisionService.makeDecision(request);
                break;
        }
        
        // 如果有人格特征，调整决策
        if (aiPersonality != null) {
            adjustDecisionByPersonality(response, aiPersonality);
        }
        
        // 如果有难度设置，调整决策
        if (difficultySetting != null) {
            adjustDecisionByDifficulty(response, difficultySetting);
        }
        
        return response;
    }
    
    /**
     * 根据AI人格特征调整决策
     */
    private void adjustDecisionByPersonality(AiDecisionResponse response, AiPersonality personality) {
        // 这里可以根据人格特征调整决策的置信度或其他属性
        // 例如，更具攻击性的人格可能会提高某些决策的置信度
        double aggressionFactor = personality.getAggressiveness() / 100.0;
        double confidenceAdjustment = aggressionFactor * 0.1; // 最多增加10%的置信度
        
        response.setConfidence(Math.min(1.0, response.getConfidence() + confidenceAdjustment));
        
        // 在推理过程中添加人格特征信息
        String personalityInfo = String.format("Personality: %s (Aggressiveness: %d, Defensiveness: %d)", 
                personality.getName(), personality.getAggressiveness(), personality.getDefensiveness());
        response.setReasoning(response.getReasoning() + "\n" + personalityInfo);
    }
    
    /**
     * 根据难度设置调整决策
     */
    private void adjustDecisionByDifficulty(AiDecisionResponse response, AiDifficultySetting difficultySetting) {
        // 根据难度级别调整决策
        // 例如，较低的难度可能会引入一些随机错误
        if (difficultySetting.getErrorRate() > 0) {
            // 这里可以实现根据错误率引入随机性的逻辑
            // 为了简化，我们只是在推理中添加难度信息
        }
        
        // 添加难度信息到推理过程
        String difficultyInfo = String.format("Difficulty: %s (Level: %d, Error Rate: %d%%)", 
                difficultySetting.getName(), difficultySetting.getLevel(), difficultySetting.getErrorRate());
        response.setReasoning(response.getReasoning() + "\n" + difficultyInfo);
    }
}