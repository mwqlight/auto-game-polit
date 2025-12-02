package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.LeaderboardCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.LeaderboardResponse;
import com.gamepolitics.cockpit.dto.response.LeaderboardEntryResponse;
import com.gamepolitics.cockpit.service.LeaderboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/leaderboards")
@RequiredArgsConstructor
public class LeaderboardController {
    
    private final LeaderboardService leaderboardService;
    
    @PostMapping
    public ApiResponse<LeaderboardResponse> createLeaderboard(@Valid @RequestBody LeaderboardCreateRequest request) {
        LeaderboardResponse response = leaderboardService.createLeaderboard(request);
        return ApiResponse.success(response);
    }
    
    @GetMapping("/{leaderboardId}")
    public ApiResponse<LeaderboardResponse> getLeaderboard(@PathVariable String leaderboardId) {
        LeaderboardResponse response = leaderboardService.getLeaderboardById(leaderboardId);
        return ApiResponse.success(response);
    }
    
    @GetMapping
    public ApiResponse<List<LeaderboardResponse>> getLeaderboardsByGameId(
            @RequestParam String gameId) {
        List<LeaderboardResponse> responses = leaderboardService.getLeaderboardsByGameId(gameId);
        return ApiResponse.success(responses);
    }
    
    @GetMapping("/{leaderboardId}/entries")
    public ApiResponse<List<LeaderboardEntryResponse>> getLeaderboardEntries(
            @PathVariable String leaderboardId) {
        List<LeaderboardEntryResponse> responses = leaderboardService.getLeaderboardEntries(leaderboardId);
        return ApiResponse.success(responses);
    }
    
    @GetMapping("/{leaderboardId}/entries/top")
    public ApiResponse<List<LeaderboardEntryResponse>> getTopLeaderboardEntries(
            @PathVariable String leaderboardId,
            @RequestParam(defaultValue = "10") int limit) {
        List<LeaderboardEntryResponse> responses = leaderboardService.getTopLeaderboardEntries(leaderboardId, limit);
        return ApiResponse.success(responses);
    }
    
    @GetMapping("/{leaderboardId}/entries/player/{userId}")
    public ApiResponse<LeaderboardEntryResponse> getPlayerRank(
            @PathVariable String leaderboardId,
            @PathVariable String userId) {
        LeaderboardEntryResponse response = leaderboardService.getPlayerRank(leaderboardId, userId);
        return ApiResponse.success(response);
    }
    
    @PutMapping("/{leaderboardId}/entries")
    public ApiResponse<Void> updatePlayerScore(
            @PathVariable String leaderboardId,
            @RequestParam String userId,
            @RequestParam String username,
            @RequestParam double score) {
        leaderboardService.updatePlayerScore(leaderboardId, userId, username, score);
        return ApiResponse.success(null);
    }
    
    @DeleteMapping("/{leaderboardId}")
    public ApiResponse<Void> deleteLeaderboard(@PathVariable String leaderboardId) {
        leaderboardService.deleteLeaderboard(leaderboardId);
        return ApiResponse.success(null);
    }
}