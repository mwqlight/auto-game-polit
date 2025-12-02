package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.AiBattleCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.AiBattleResponse;
import com.gamepolitics.cockpit.service.AiBattleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ai-battles")
@RequiredArgsConstructor
public class AiBattleController {

    private final AiBattleService aiBattleService;

    @PostMapping
    public ApiResponse<AiBattleResponse> createAiBattle(@RequestBody AiBattleCreateRequest request) {
        AiBattleResponse response = aiBattleService.createAiBattle(request);
        return ApiResponse.success("AI Battle created successfully", response);
    }

    @GetMapping("/{battleId}")
    public ApiResponse<AiBattleResponse> getAiBattleById(@PathVariable String battleId) {
        AiBattleResponse response = aiBattleService.getAiBattleById(battleId);
        return ApiResponse.success(response);
    }

    @GetMapping
    public ApiResponse<List<AiBattleResponse>> getAllAiBattles() {
        List<AiBattleResponse> responses = aiBattleService.getAllAiBattles();
        return ApiResponse.success(responses);
    }

    @DeleteMapping("/{battleId}")
    public ApiResponse<Void> deleteAiBattle(@PathVariable String battleId) {
        aiBattleService.deleteAiBattle(battleId);
        return ApiResponse.success("AI Battle deleted successfully", null);
    }
}