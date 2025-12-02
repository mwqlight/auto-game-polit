package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.response.LeaderboardEntryResponse;
import com.gamepolitics.cockpit.entity.Leaderboard;
import com.gamepolitics.cockpit.entity.LeaderboardEntry;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.LeaderboardRepository;
import com.gamepolitics.cockpit.repository.LeaderboardEntryRepository;
import com.gamepolitics.cockpit.service.LeaderboardEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaderboardEntryServiceImpl implements LeaderboardEntryService {
    
    private final LeaderboardRepository leaderboardRepository;
    private final LeaderboardEntryRepository leaderboardEntryRepository;
    
    @Override
    @Transactional
    public void submitScore(String leaderboardId, String userId, String username, double score) {
        // 检查排行榜是否存在
        Leaderboard leaderboard = leaderboardRepository.findByLeaderboardId(leaderboardId)
                .orElseThrow(() -> new BusinessException("排行榜不存在"));
        
        // 查找或创建条目
        LeaderboardEntry entry = leaderboardEntryRepository
                .findByLeaderboardIdAndUserId(leaderboardId, userId)
                .orElse(new LeaderboardEntry());
        
        entry.setLeaderboardId(leaderboardId);
        entry.setUserId(userId);
        entry.setUsername(username);
        
        // 只有当新分数更高时才更新
        if (entry.getScore() == null || score > entry.getScore()) {
            entry.setScore(score);
            leaderboardEntryRepository.save(entry);
            
            // 重新计算排名
            recalculateRanks(leaderboardId);
        }
    }
    
    @Override
    public List<LeaderboardEntryResponse> getLeaderboardEntries(String leaderboardId) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        return leaderboardEntryRepository.findByLeaderboardIdOrderByRankAsc(leaderboardId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<LeaderboardEntryResponse> getTopEntries(String leaderboardId, int limit) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        return leaderboardEntryRepository.findTopEntriesByLeaderboardId(leaderboardId, limit)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public LeaderboardEntryResponse getPlayerRank(String leaderboardId, String userId) {
        if (!leaderboardRepository.existsByLeaderboardId(leaderboardId)) {
            throw new BusinessException("排行榜不存在");
        }
        
        LeaderboardEntry entry = leaderboardEntryRepository
                .findByLeaderboardIdAndUserId(leaderboardId, userId)
                .orElseThrow(() -> new BusinessException("玩家在该排行榜中没有记录"));
        
        return convertToResponse(entry);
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
    
    private LeaderboardEntryResponse convertToResponse(LeaderboardEntry entry) {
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