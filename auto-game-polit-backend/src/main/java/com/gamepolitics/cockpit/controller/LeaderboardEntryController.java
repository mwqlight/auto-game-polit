package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.LeaderboardEntryResponse;
import com.gamepolitics.cockpit.service.LeaderboardEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leaderboard-entries")
@RequiredArgsConstructor
public class LeaderboardEntryController {
    
    private final LeaderboardEntryService leaderboardEntryService;
    
    @PostMapping("/submit")
    public ApiResponse<Void> submitScore(
            @RequestParam String leaderboardId,
            @RequestParam String userId,
            @RequestParam String username,
            @RequestParam double score) {
        leaderboardEntryService.submitScore(leaderboardId, userId, username, score);
        return ApiResponse.success("分数提交成功", null);
    }
    
    @GetMapping("/{leaderboardId}")
    public ApiResponse<List<LeaderboardEntryResponse>> getLeaderboardEntries(
            @PathVariable String leaderboardId) {
        List<LeaderboardEntryResponse> responses = leaderboardEntryService.getLeaderboardEntries(leaderboardId);
        return ApiResponse.success(responses);
    }
    
    @GetMapping("/{leaderboardId}/top")
    public ApiResponse<List<LeaderboardEntryResponse>> getTopEntries(
            @PathVariable String leaderboardId,
            @RequestParam(defaultValue = "10") int limit) {
        List<LeaderboardEntryResponse> responses = leaderboardEntryService.getTopEntries(leaderboardId, limit);
        return ApiResponse.success(responses);
    }
    
    @GetMapping("/{leaderboardId}/player/{userId}")
    public ApiResponse<LeaderboardEntryResponse> getPlayerRank(
            @PathVariable String leaderboardId,
            @PathVariable String userId) {
        LeaderboardEntryResponse response = leaderboardEntryService.getPlayerRank(leaderboardId, userId);
        return ApiResponse.success(response);
    }
}