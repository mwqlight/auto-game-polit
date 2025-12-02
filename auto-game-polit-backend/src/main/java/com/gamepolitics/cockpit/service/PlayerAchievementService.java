package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.response.AchievementResponse;
import java.util.List;

public interface PlayerAchievementService {
    List<AchievementResponse> getPlayerAchievements(String userId);
    void unlockAchievement(String userId, String achievementId);
    boolean hasUnlockedAchievement(String userId, String achievementId);
    void updateAchievementProgress(String userId, String achievementId, double progress);
}