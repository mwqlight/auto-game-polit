package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.AiEngineCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.AiEngineResponse;
import com.gamepolitics.cockpit.service.AiEngineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ai-engines")
@RequiredArgsConstructor
public class AiEngineController {

    private final AiEngineService aiEngineService;

    @PostMapping
    public ApiResponse<AiEngineResponse> createAiEngine(@RequestBody AiEngineCreateRequest request) {
        AiEngineResponse response = aiEngineService.createAiEngine(request);
        return ApiResponse.success("AI Engine created successfully", response);
    }

    @GetMapping("/{engineId}")
    public ApiResponse<AiEngineResponse> getAiEngineById(@PathVariable String engineId) {
        AiEngineResponse response = aiEngineService.getAiEngineById(engineId);
        return ApiResponse.success(response);
    }

    @GetMapping
    public ApiResponse<List<AiEngineResponse>> getAllAiEngines() {
        List<AiEngineResponse> responses = aiEngineService.getAllAiEngines();
        return ApiResponse.success(responses);
    }

    @DeleteMapping("/{engineId}")
    public ApiResponse<Void> deleteAiEngine(@PathVariable String engineId) {
        aiEngineService.deleteAiEngine(engineId);
        return ApiResponse.success("AI Engine deleted successfully", null);
    }
}