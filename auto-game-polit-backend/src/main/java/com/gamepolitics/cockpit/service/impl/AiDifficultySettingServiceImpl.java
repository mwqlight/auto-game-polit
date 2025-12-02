package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.AiDifficultySettingCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiDifficultySettingResponse;
import com.gamepolitics.cockpit.entity.AiDifficultySetting;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.AiDifficultySettingRepository;
import com.gamepolitics.cockpit.service.AiDifficultySettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiDifficultySettingServiceImpl implements AiDifficultySettingService {
    
    private final AiDifficultySettingRepository aiDifficultySettingRepository;
    
    @Override
    public AiDifficultySettingResponse createAiDifficultySetting(AiDifficultySettingCreateRequest request) {
        // 检查是否已存在相同游戏和级别的设置
        if (aiDifficultySettingRepository.findByGameIdAndLevel(request.getGameId(), request.getLevel()).isPresent()) {
            throw new BusinessException("该游戏的该难度级别已存在");
        }
        
        AiDifficultySetting aiDifficultySetting = new AiDifficultySetting();
        aiDifficultySetting.setDifficultyId(UUID.randomUUID().toString());
        aiDifficultySetting.setGameId(request.getGameId());
        aiDifficultySetting.setLevel(request.getLevel());
        aiDifficultySetting.setName(request.getName());
        aiDifficultySetting.setDescription(request.getDescription());
        aiDifficultySetting.setThinkingTimeMs(request.getThinkingTimeMs());
        aiDifficultySetting.setErrorRate(request.getErrorRate());
        aiDifficultySetting.setStrategyDepth(request.getStrategyDepth());
        aiDifficultySetting.setResourceManagement(request.getResourceManagement());
        
        AiDifficultySetting savedSetting = aiDifficultySettingRepository.save(aiDifficultySetting);
        return convertToResponse(savedSetting);
    }
    
    @Override
    public AiDifficultySettingResponse getAiDifficultySettingById(String difficultyId) {
        AiDifficultySetting aiDifficultySetting = aiDifficultySettingRepository.findByDifficultyId(difficultyId)
                .orElseThrow(() -> new BusinessException("AI难度设置不存在"));
        return convertToResponse(aiDifficultySetting);
    }
    
    @Override
    public AiDifficultySettingResponse getAiDifficultySettingByGameAndLevel(String gameId, Integer level) {
        AiDifficultySetting aiDifficultySetting = aiDifficultySettingRepository.findByGameIdAndLevel(gameId, level)
                .orElseThrow(() -> new BusinessException("指定游戏和级别的AI难度设置不存在"));
        return convertToResponse(aiDifficultySetting);
    }
    
    @Override
    public List<AiDifficultySettingResponse> getAiDifficultySettingsByGameId(String gameId) {
        return aiDifficultySettingRepository.findByGameId(gameId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AiDifficultySettingResponse> getAllAiDifficultySettings() {
        return aiDifficultySettingRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteAiDifficultySetting(String difficultyId) {
        AiDifficultySetting aiDifficultySetting = aiDifficultySettingRepository.findByDifficultyId(difficultyId)
                .orElseThrow(() -> new BusinessException("AI难度设置不存在"));
        aiDifficultySettingRepository.delete(aiDifficultySetting);
    }
    
    private AiDifficultySettingResponse convertToResponse(AiDifficultySetting aiDifficultySetting) {
        AiDifficultySettingResponse response = new AiDifficultySettingResponse();
        response.setDifficultyId(aiDifficultySetting.getDifficultyId());
        response.setGameId(aiDifficultySetting.getGameId());
        response.setLevel(aiDifficultySetting.getLevel());
        response.setName(aiDifficultySetting.getName());
        response.setDescription(aiDifficultySetting.getDescription());
        response.setThinkingTimeMs(aiDifficultySetting.getThinkingTimeMs());
        response.setErrorRate(aiDifficultySetting.getErrorRate());
        response.setStrategyDepth(aiDifficultySetting.getStrategyDepth());
        response.setResourceManagement(aiDifficultySetting.getResourceManagement());
        response.setCreatedAt(aiDifficultySetting.getCreatedAt());
        return response;
    }
}