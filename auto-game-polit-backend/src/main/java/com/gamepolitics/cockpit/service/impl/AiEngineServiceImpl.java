package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.AiEngineCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiEngineResponse;
import com.gamepolitics.cockpit.entity.AiEngine;
import com.gamepolitics.cockpit.exception.GameNotFoundException;
import com.gamepolitics.cockpit.repository.AiEngineRepository;
import com.gamepolitics.cockpit.service.AiEngineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiEngineServiceImpl implements AiEngineService {

    private final AiEngineRepository aiEngineRepository;

    @Override
    public AiEngineResponse createAiEngine(AiEngineCreateRequest request) {
        // Check if AI engine already exists
        if (aiEngineRepository.existsByEngineId(request.getEngineId())) {
            throw new RuntimeException("AI Engine with ID " + request.getEngineId() + " already exists");
        }

        // Convert DTO to Entity
        AiEngine aiEngine = new AiEngine();
        aiEngine.setEngineId(request.getEngineId());
        aiEngine.setName(request.getName());
        aiEngine.setDescription(request.getDescription());
        aiEngine.setVersion(request.getVersion());
        aiEngine.setType(request.getType());
        aiEngine.setDifficultyLevel(request.getDifficultyLevel());
        aiEngine.setStatus("ACTIVE");

        // Save to database
        AiEngine savedAiEngine = aiEngineRepository.save(aiEngine);

        // Convert Entity to Response DTO
        return convertToResponse(savedAiEngine);
    }

    @Override
    public AiEngineResponse getAiEngineById(String engineId) {
        AiEngine aiEngine = aiEngineRepository.findByEngineId(engineId)
                .orElseThrow(() -> new GameNotFoundException("AI Engine not found with ID: " + engineId));
        return convertToResponse(aiEngine);
    }

    @Override
    public List<AiEngineResponse> getAllAiEngines() {
        return aiEngineRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAiEngine(String engineId) {
        AiEngine aiEngine = aiEngineRepository.findByEngineId(engineId)
                .orElseThrow(() -> new GameNotFoundException("AI Engine not found with ID: " + engineId));
        aiEngineRepository.delete(aiEngine);
    }

    private AiEngineResponse convertToResponse(AiEngine aiEngine) {
        AiEngineResponse response = new AiEngineResponse();
        response.setEngineId(aiEngine.getEngineId());
        response.setName(aiEngine.getName());
        response.setDescription(aiEngine.getDescription());
        response.setVersion(aiEngine.getVersion());
        response.setType(aiEngine.getType());
        response.setDifficultyLevel(aiEngine.getDifficultyLevel());
        response.setStatus(aiEngine.getStatus());
        response.setCreatedAt(aiEngine.getCreatedAt());
        return response;
    }
}