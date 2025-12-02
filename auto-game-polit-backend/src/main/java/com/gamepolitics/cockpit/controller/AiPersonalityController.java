package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.AiPersonalityCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.AiPersonalityResponse;
import com.gamepolitics.cockpit.service.AiPersonalityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ai-personalities")
@RequiredArgsConstructor
public class AiPersonalityController {
    
    private final AiPersonalityService aiPersonalityService;
    
    @PostMapping
    public ApiResponse<AiPersonalityResponse> createAiPersonality(@RequestBody AiPersonalityCreateRequest request) {
        AiPersonalityResponse response = aiPersonalityService.createAiPersonality(request);
        return ApiResponse.success("AI个性配置创建成功", response);
    }
    
    @GetMapping("/{personalityId}")
    public ApiResponse<AiPersonalityResponse> getAiPersonalityById(@PathVariable String personalityId) {
        AiPersonalityResponse response = aiPersonalityService.getAiPersonalityById(personalityId);
        return ApiResponse.success(response);
    }
    
    @GetMapping
    public ApiResponse<List<AiPersonalityResponse>> getAllAiPersonalities() {
        List<AiPersonalityResponse> responses = aiPersonalityService.getAllAiPersonalities();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{personalityId}")
    public ApiResponse<Void> deleteAiPersonality(@PathVariable String personalityId) {
        aiPersonalityService.deleteAiPersonality(personalityId);
        return ApiResponse.success("AI个性配置删除成功", null);
    }
}