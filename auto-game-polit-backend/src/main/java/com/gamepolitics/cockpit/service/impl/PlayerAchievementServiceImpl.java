package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.response.AchievementResponse;
import com.gamepolitics.cockpit.entity.Achievement;
import com.gamepolitics.cockpit.entity.PlayerAchievement;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.AchievementRepository;
import com.gamepolitics.cockpit.repository.PlayerAchievementRepository;
import com.gamepolitics.cockpit.service.PlayerAchievementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerAchievementServiceImpl implements PlayerAchievementService {
    
    private final PlayerAchievementRepository playerAchievementRepository;
    private final AchievementRepository achievementRepository;
    
    @Override
    public List<AchievementResponse> getPlayerAchievements(String userId) {
        return playerAchievementRepository.findByUserId(userId).stream()
                .map(playerAchievement -> {
                    Achievement achievement = achievementRepository
                            .findByAchievementId(playerAchievement.getAchievementId())
                            .orElseThrow(() -> new BusinessException("成就不存在"));
                    return convertToResponse(achievement);
                })
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public void unlockAchievement(String userId, String achievementId) {
        if (!achievementRepository.existsByAchievementId(achievementId)) {
            throw new BusinessException("成就不存在");
        }
        
        if (playerAchievementRepository.existsByUserIdAndAchievementId(userId, achievementId)) {
            throw new BusinessException("成就已解锁");
        }
        
        PlayerAchievement playerAchievement = new PlayerAchievement();
        playerAchievement.setUserId(userId);
        playerAchievement.setAchievementId(achievementId);
        playerAchievement.setProgress(1.0); // 完成进度100%
        
        playerAchievementRepository.save(playerAchievement);
    }
    
    @Override
    public boolean hasUnlockedAchievement(String userId, String achievementId) {
        return playerAchievementRepository.existsByUserIdAndAchievementId(userId, achievementId);
    }
    
    @Override
    @Transactional
    public void updateAchievementProgress(String userId, String achievementId, double progress) {
        if (!achievementRepository.existsByAchievementId(achievementId)) {
            throw new BusinessException("成就不存在");
        }
        
        PlayerAchievement playerAchievement = playerAchievementRepository
                .findByUserIdAndAchievementId(userId, achievementId)
                .orElse(new PlayerAchievement());
        
        playerAchievement.setUserId(userId);
        playerAchievement.setAchievementId(achievementId);
        playerAchievement.setProgress(Math.min(progress, 1.0)); // 最大值为1.0
        
        // 如果进度达到100%，则解锁成就
        if (progress >= 1.0) {
            playerAchievement.setProgress(1.0);
        }
        
        playerAchievementRepository.save(playerAchievement);
    }
    
    private AchievementResponse convertToResponse(Achievement achievement) {
        AchievementResponse response = new AchievementResponse();
        response.setAchievementId(achievement.getAchievementId());
        response.setName(achievement.getName());
        response.setDescription(achievement.getDescription());
        response.setIconUrl(achievement.getIconUrl());
        response.setPoints(achievement.getPoints());
        response.setCategory(achievement.getCategory());
        response.setCriteria(achievement.getCriteria());
        response.setCreatedAt(achievement.getCreatedAt());
        response.setUpdatedAt(achievement.getUpdatedAt());
        return response;
    }
}