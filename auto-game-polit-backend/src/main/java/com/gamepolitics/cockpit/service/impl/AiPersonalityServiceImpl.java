package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.AiPersonalityCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiPersonalityResponse;
import com.gamepolitics.cockpit.entity.AiPersonality;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.AiPersonalityRepository;
import com.gamepolitics.cockpit.service.AiPersonalityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiPersonalityServiceImpl implements AiPersonalityService {
    
    private final AiPersonalityRepository aiPersonalityRepository;
    
    @Override
    public AiPersonalityResponse createAiPersonality(AiPersonalityCreateRequest request) {
        AiPersonality aiPersonality = new AiPersonality();
        aiPersonality.setPersonalityId(UUID.randomUUID().toString());
        aiPersonality.setName(request.getName());
        aiPersonality.setDescription(request.getDescription());
        aiPersonality.setAggressiveness(request.getAggressiveness());
        aiPersonality.setDefensiveness(request.getDefensiveness());
        aiPersonality.setRiskTaking(request.getRiskTaking());
        aiPersonality.setPlanning(request.getPlanning());
        aiPersonality.setReactionSpeed(request.getReactionSpeed());
        
        AiPersonality savedPersonality = aiPersonalityRepository.save(aiPersonality);
        return convertToResponse(savedPersonality);
    }
    
    @Override
    public AiPersonalityResponse getAiPersonalityById(String personalityId) {
        AiPersonality aiPersonality = aiPersonalityRepository.findByPersonalityId(personalityId)
                .orElseThrow(() -> new BusinessException("AI个性配置不存在"));
        return convertToResponse(aiPersonality);
    }
    
    @Override
    public List<AiPersonalityResponse> getAllAiPersonalities() {
        return aiPersonalityRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteAiPersonality(String personalityId) {
        AiPersonality aiPersonality = aiPersonalityRepository.findByPersonalityId(personalityId)
                .orElseThrow(() -> new BusinessException("AI个性配置不存在"));
        aiPersonalityRepository.delete(aiPersonality);
    }
    
    private AiPersonalityResponse convertToResponse(AiPersonality aiPersonality) {
        AiPersonalityResponse response = new AiPersonalityResponse();
        response.setPersonalityId(aiPersonality.getPersonalityId());
        response.setName(aiPersonality.getName());
        response.setDescription(aiPersonality.getDescription());
        response.setAggressiveness(aiPersonality.getAggressiveness());
        response.setDefensiveness(aiPersonality.getDefensiveness());
        response.setRiskTaking(aiPersonality.getRiskTaking());
        response.setPlanning(aiPersonality.getPlanning());
        response.setReactionSpeed(aiPersonality.getReactionSpeed());
        response.setCreatedAt(aiPersonality.getCreatedAt());
        return response;
    }
}