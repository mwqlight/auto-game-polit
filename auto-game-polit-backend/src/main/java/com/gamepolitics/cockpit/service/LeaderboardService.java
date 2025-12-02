package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.LeaderboardCreateRequest;
import com.gamepolitics.cockpit.dto.response.LeaderboardResponse;
import com.gamepolitics.cockpit.dto.response.LeaderboardEntryResponse;
import java.util.List;

public interface LeaderboardService {
    LeaderboardResponse createLeaderboard(LeaderboardCreateRequest request);
    LeaderboardResponse getLeaderboardById(String leaderboardId);
    List<LeaderboardResponse> getLeaderboardsByGameId(String gameId);
    List<LeaderboardEntryResponse> getLeaderboardEntries(String leaderboardId);
    List<LeaderboardEntryResponse> getTopLeaderboardEntries(String leaderboardId, int limit);
    LeaderboardEntryResponse getPlayerRank(String leaderboardId, String userId);
    void updatePlayerScore(String leaderboardId, String userId, String username, double score);
    void deleteLeaderboard(String leaderboardId);
}