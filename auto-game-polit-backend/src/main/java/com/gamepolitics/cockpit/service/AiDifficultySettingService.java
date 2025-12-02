package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiDifficultySettingCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiDifficultySettingResponse;

import java.util.List;

public interface AiDifficultySettingService {
    AiDifficultySettingResponse createAiDifficultySetting(AiDifficultySettingCreateRequest request);
    AiDifficultySettingResponse getAiDifficultySettingById(String difficultyId);
    AiDifficultySettingResponse getAiDifficultySettingByGameAndLevel(String gameId, Integer level);
    List<AiDifficultySettingResponse> getAiDifficultySettingsByGameId(String gameId);
    List<AiDifficultySettingResponse> getAllAiDifficultySettings();
    void deleteAiDifficultySetting(String difficultyId);
}