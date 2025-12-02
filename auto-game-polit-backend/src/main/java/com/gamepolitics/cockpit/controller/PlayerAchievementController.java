package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.AchievementResponse;
import com.gamepolitics.cockpit.service.PlayerAchievementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/player-achievements")
@RequiredArgsConstructor
public class PlayerAchievementController {
    
    private final PlayerAchievementService playerAchievementService;
    
    @GetMapping("/{userId}")
    public ApiResponse<List<AchievementResponse>> getPlayerAchievements(@PathVariable String userId) {
        List<AchievementResponse> responses = playerAchievementService.getPlayerAchievements(userId);
        return ApiResponse.success(responses);
    }
    
    @PostMapping("/{userId}/unlock/{achievementId}")
    public ApiResponse<Void> unlockAchievement(
            @PathVariable String userId,
            @PathVariable String achievementId) {
        playerAchievementService.unlockAchievement(userId, achievementId);
        return ApiResponse.success(null);
    }
    
    @GetMapping("/{userId}/check/{achievementId}")
    public ApiResponse<Boolean> hasUnlockedAchievement(
            @PathVariable String userId,
            @PathVariable String achievementId) {
        boolean hasUnlocked = playerAchievementService.hasUnlockedAchievement(userId, achievementId);
        return ApiResponse.success(hasUnlocked);
    }
    
    @PutMapping("/{userId}/progress/{achievementId}")
    public ApiResponse<Void> updateAchievementProgress(
            @PathVariable String userId,
            @PathVariable String achievementId,
            @RequestParam int progress) {
        playerAchievementService.updateAchievementProgress(userId, achievementId, progress);
        return ApiResponse.success(null);
    }
}