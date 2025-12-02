package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.AchievementCreateRequest;
import com.gamepolitics.cockpit.dto.response.AchievementResponse;
import com.gamepolitics.cockpit.entity.Achievement;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.AchievementRepository;
import com.gamepolitics.cockpit.service.AchievementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AchievementServiceImpl implements AchievementService {
    
    private final AchievementRepository achievementRepository;
    
    @Override
    public AchievementResponse createAchievement(AchievementCreateRequest request) {
        Achievement achievement = new Achievement();
        achievement.setName(request.getName());
        achievement.setDescription(request.getDescription());
        achievement.setIconUrl(request.getIconUrl());
        achievement.setPoints(request.getPoints());
        achievement.setCategory(request.getCategory());
        achievement.setCriteria(request.getCriteria());
        
        Achievement savedAchievement = achievementRepository.save(achievement);
        return convertToResponse(savedAchievement);
    }
    
    @Override
    public AchievementResponse getAchievementById(String achievementId) {
        Achievement achievement = achievementRepository.findByAchievementId(achievementId)
                .orElseThrow(() -> new BusinessException("成就不存在"));
        return convertToResponse(achievement);
    }
    
    @Override
    public List<AchievementResponse> getAllAchievements() {
        return achievementRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AchievementResponse> getAchievementsByCategory(String category) {
        return achievementRepository.findByCategory(category).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteAchievement(String achievementId) {
        Achievement achievement = achievementRepository.findByAchievementId(achievementId)
                .orElseThrow(() -> new BusinessException("成就不存在"));
        achievementRepository.delete(achievement);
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