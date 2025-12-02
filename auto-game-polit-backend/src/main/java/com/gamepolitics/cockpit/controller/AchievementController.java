package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.AchievementCreateRequest;
import com.gamepolitics.cockpit.dto.response.AchievementResponse;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.service.AchievementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/achievements")
@RequiredArgsConstructor
public class AchievementController {
    
    private final AchievementService achievementService;
    
    @PostMapping
    public ApiResponse<AchievementResponse> createAchievement(@RequestBody AchievementCreateRequest request) {
        AchievementResponse response = achievementService.createAchievement(request);
        return ApiResponse.success("成就创建成功", response);
    }
    
    @GetMapping("/{achievementId}")
    public ApiResponse<AchievementResponse> getAchievementById(@PathVariable String achievementId) {
        AchievementResponse response = achievementService.getAchievementById(achievementId);
        return ApiResponse.success(response);
    }
    
    @GetMapping
    public ApiResponse<List<AchievementResponse>> getAllAchievements() {
        List<AchievementResponse> response = achievementService.getAllAchievements();
        return ApiResponse.success(response);
    }
    
    @GetMapping("/category/{category}")
    public ApiResponse<List<AchievementResponse>> getAchievementsByCategory(@PathVariable String category) {
        List<AchievementResponse> response = achievementService.getAchievementsByCategory(category);
        return ApiResponse.success(response);
    }
    
    @DeleteMapping("/{achievementId}")
    public ApiResponse<Void> deleteAchievement(@PathVariable String achievementId) {
        achievementService.deleteAchievement(achievementId);
        return ApiResponse.success("成就删除成功", null);
    }
}