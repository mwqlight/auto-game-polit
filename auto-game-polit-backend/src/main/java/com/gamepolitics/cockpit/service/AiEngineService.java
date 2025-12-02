package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiEngineCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiEngineResponse;
import java.util.List;

public interface AiEngineService {
    AiEngineResponse createAiEngine(AiEngineCreateRequest request);
    AiEngineResponse getAiEngineById(String engineId);
    List<AiEngineResponse> getAllAiEngines();
    void deleteAiEngine(String engineId);
}