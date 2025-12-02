package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.LeaderboardCreateRequest;
import com.gamepolitics.cockpit.dto.response.LeaderboardResponse;
import com.gamepolitics.cockpit.dto.response.LeaderboardEntryResponse;
import com.gamepolitics.cockpit.entity.Leaderboard;
import com.gamepolitics.cockpit.entity.LeaderboardEntry;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.LeaderboardRepository;
import com.gamepolitics.cockpit.repository.LeaderboardEntryRepository;
import com.gamepolitics.cockpit.service.LeaderboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaderboardServiceImpl implements LeaderboardService {
    
    private final LeaderboardRepository leaderboardRepository;
    private final LeaderboardEntryRepository leaderboardEntryRepository;
    
    @Override
    public LeaderboardResponse createLeaderboard(LeaderboardCreateRequest request) {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.setGameId(request.getGameId());
        leaderboard.setName(request.getName());
        leaderboard.setDescription(request.getDescription());
        leaderboard.setScoringRule(request.getScoringRule());
        leaderboard.setPeriod(request.getPeriod());
        
        Leaderboard savedLeaderboard = leaderboardRepository.save(leaderboard);
        return convertToResponse(savedLeaderboard);
    }
    
    @Override
    public LeaderboardResponse getLeaderboardById(String leaderboardId) {
        Leaderboard leaderboard = leaderboardRepository.findByLeaderboardId(leaderboardId)
                .orElseThrow(() -> new BusinessException("排行榜不存在"));
        return convertToResponse(leaderboard);
    }
    
    @Override
    public List<LeaderboardResponse> getLeaderboardsByGameId(String gameId) {
        return leaderboardRepository.findByGameId(gameId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<LeaderboardEntryResponse> getLeaderboardEntries(String leaderboardId) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        return leaderboardEntryRepository.findByLeaderboardIdOrderByRankAsc(leaderboardId)
                .stream()
                .map(this::convertToEntryResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<LeaderboardEntryResponse> getTopLeaderboardEntries(String leaderboardId, int limit) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        return leaderboardEntryRepository.findTopEntriesByLeaderboardId(leaderboardId, limit)
                .stream()
                .map(this::convertToEntryResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public LeaderboardEntryResponse getPlayerRank(String leaderboardId, String userId) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        LeaderboardEntry entry = leaderboardEntryRepository.findByLeaderboardIdAndUserId(leaderboardId, userId)
                .orElseThrow(() -> new BusinessException("玩家在该排行榜中没有记录"));
        
        return convertToEntryResponse(entry);
    }
    
    @Override
    @Transactional
    public void updatePlayerScore(String leaderboardId, String userId, String username, double score) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        // 查找或创建玩家条目
        LeaderboardEntry entry = leaderboardEntryRepository.findByLeaderboardIdAndUserId(leaderboardId, userId)
                .orElse(new LeaderboardEntry());
        
        entry.setLeaderboardId(leaderboardId);
        entry.setUserId(userId);
        entry.setUsername(username);
        entry.setScore(score);
        
        // 保存条目
        leaderboardEntryRepository.save(entry);
        
        // 重新计算排名
        recalculateRanks(leaderboardId);
    }
    
    @Override
    public void deleteLeaderboard(String leaderboardId) {
        Leaderboard leaderboard = leaderboardRepository.findByLeaderboardId(leaderboardId)
                .orElseThrow(() -> new BusinessException("排行榜不存在"));
        leaderboardRepository.delete(leaderboard);
    }
    
    private void recalculateRanks(String leaderboardId) {
        List<LeaderboardEntry> entries = leaderboardEntryRepository
                .findByLeaderboardIdOrderByScoreDesc(leaderboardId);
        
        int rank = 1;
        for (LeaderboardEntry entry : entries) {
            entry.setRank(rank++);
            leaderboardEntryRepository.save(entry);
        }
    }
    
    private LeaderboardResponse convertToResponse(Leaderboard leaderboard) {
        LeaderboardResponse response = new LeaderboardResponse();
        response.setLeaderboardId(leaderboard.getLeaderboardId());
        response.setGameId(leaderboard.getGameId());
        response.setName(leaderboard.getName());
        response.setDescription(leaderboard.getDescription());
        response.setScoringRule(leaderboard.getScoringRule());
        response.setPeriod(leaderboard.getPeriod());
        response.setCreatedAt(leaderboard.getCreatedAt());
        response.setUpdatedAt(leaderboard.getUpdatedAt());
        return response;
    }
    
    private LeaderboardEntryResponse convertToEntryResponse(LeaderboardEntry entry) {
        LeaderboardEntryResponse response = new LeaderboardEntryResponse();
        response.setLeaderboardId(entry.getLeaderboardId());
        response.setUserId(entry.getUserId());
        response.setUsername(entry.getUsername());
        response.setScore(entry.getScore());
        response.setRank(entry.getRank());
        response.setMetadata(entry.getMetadata());
        response.setLastUpdated(entry.getLastUpdated());
        return response;
    }
}