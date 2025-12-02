package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiPersonalityCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiPersonalityResponse;

import java.util.List;

public interface AiPersonalityService {
    AiPersonalityResponse createAiPersonality(AiPersonalityCreateRequest request);
    AiPersonalityResponse getAiPersonalityById(String personalityId);
    List<AiPersonalityResponse> getAllAiPersonalities();
    void deleteAiPersonality(String personalityId);
}