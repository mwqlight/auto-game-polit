package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.response.LeaderboardEntryResponse;
import java.util.List;

public interface LeaderboardEntryService {
    void submitScore(String leaderboardId, String userId, String username, double score);
    List<LeaderboardEntryResponse> getLeaderboardEntries(String leaderboardId);
    List<LeaderboardEntryResponse> getTopEntries(String leaderboardId, int limit);
    LeaderboardEntryResponse getPlayerRank(String leaderboardId, String userId);
}