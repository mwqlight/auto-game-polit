package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AchievementCreateRequest;
import com.gamepolitics.cockpit.dto.response.AchievementResponse;
import java.util.List;

public interface AchievementService {
    AchievementResponse createAchievement(AchievementCreateRequest request);
    AchievementResponse getAchievementById(String achievementId);
    List<AchievementResponse> getAllAchievements();
    List<AchievementResponse> getAchievementsByCategory(String category);
    void deleteAchievement(String achievementId);
}