package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.AiDifficultySettingCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.AiDifficultySettingResponse;
import com.gamepolitics.cockpit.service.AiDifficultySettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ai-difficulty-settings")
@RequiredArgsConstructor
public class AiDifficultySettingController {
    
    private final AiDifficultySettingService aiDifficultySettingService;
    
    @PostMapping
    public ApiResponse<AiDifficultySettingResponse> createAiDifficultySetting(@RequestBody AiDifficultySettingCreateRequest request) {
        AiDifficultySettingResponse response = aiDifficultySettingService.createAiDifficultySetting(request);
        return ApiResponse.success("AI难度设置创建成功", response);
    }
    
    @GetMapping("/{difficultyId}")
    public ApiResponse<AiDifficultySettingResponse> getAiDifficultySettingById(@PathVariable String difficultyId) {
        AiDifficultySettingResponse response = aiDifficultySettingService.getAiDifficultySettingById(difficultyId);
        return ApiResponse.success(response);
    }
    
    @GetMapping("/game/{gameId}/level/{level}")
    public ApiResponse<AiDifficultySettingResponse> getAiDifficultySettingByGameAndLevel(
            @PathVariable String gameId, @PathVariable Integer level) {
        AiDifficultySettingResponse response = aiDifficultySettingService.getAiDifficultySettingByGameAndLevel(gameId, level);
        return ApiResponse.success(response);
    }
    
    @GetMapping("/game/{gameId}")
    public ApiResponse<List<AiDifficultySettingResponse>> getAiDifficultySettingsByGameId(@PathVariable String gameId) {
        List<AiDifficultySettingResponse> responses = aiDifficultySettingService.getAiDifficultySettingsByGameId(gameId);
        return ApiResponse.success(responses);
    }
    
    @GetMapping
    public ApiResponse<List<AiDifficultySettingResponse>> getAllAiDifficultySettings() {
        List<AiDifficultySettingResponse> responses = aiDifficultySettingService.getAllAiDifficultySettings();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{difficultyId}")
    public ApiResponse<Void> deleteAiDifficultySetting(@PathVariable String difficultyId) {
        aiDifficultySettingService.deleteAiDifficultySetting(difficultyId);
        return ApiResponse.success("AI难度设置删除成功", null);
    }
}