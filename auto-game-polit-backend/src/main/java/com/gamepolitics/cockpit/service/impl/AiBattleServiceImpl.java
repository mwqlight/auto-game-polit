package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.AiBattleCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiBattleResponse;
import com.gamepolitics.cockpit.entity.AiBattle;
import com.gamepolitics.cockpit.exception.GameNotFoundException;
import com.gamepolitics.cockpit.repository.AiBattleRepository;
import com.gamepolitics.cockpit.service.AiBattleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiBattleServiceImpl implements AiBattleService {

    private final AiBattleRepository aiBattleRepository;

    @Override
    public AiBattleResponse createAiBattle(AiBattleCreateRequest request) {
        // Generate unique battle ID
        String battleId = "BATTLE_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Check if AI battle already exists
        if (aiBattleRepository.existsByBattleId(battleId)) {
            throw new RuntimeException("AI Battle with ID " + battleId + " already exists");
        }

        // Convert DTO to Entity
        AiBattle aiBattle = new AiBattle();
        aiBattle.setBattleId(battleId);
        aiBattle.setGameId(request.getGameId());
        aiBattle.setPlayerAiEngineId(request.getPlayerAiEngineId());
        aiBattle.setOpponentAiEngineId(request.getOpponentAiEngineId());
        aiBattle.setStatus("WAITING");

        // Save to database
        AiBattle savedAiBattle = aiBattleRepository.save(aiBattle);

        // Convert Entity to Response DTO
        return convertToResponse(savedAiBattle);
    }

    @Override
    public AiBattleResponse getAiBattleById(String battleId) {
        AiBattle aiBattle = aiBattleRepository.findByBattleId(battleId)
                .orElseThrow(() -> new GameNotFoundException("AI Battle not found with ID: " + battleId));
        return convertToResponse(aiBattle);
    }

    @Override
    public List<AiBattleResponse> getAllAiBattles() {
        return aiBattleRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAiBattle(String battleId) {
        AiBattle aiBattle = aiBattleRepository.findByBattleId(battleId)
                .orElseThrow(() -> new GameNotFoundException("AI Battle not found with ID: " + battleId));
        aiBattleRepository.delete(aiBattle);
    }

    private AiBattleResponse convertToResponse(AiBattle aiBattle) {
        AiBattleResponse response = new AiBattleResponse();
        response.setBattleId(aiBattle.getBattleId());
        response.setGameId(aiBattle.getGameId());
        response.setPlayerAiEngineId(aiBattle.getPlayerAiEngineId());
        response.setOpponentAiEngineId(aiBattle.getOpponentAiEngineId());
        response.setStatus(aiBattle.getStatus());
        response.setResult(aiBattle.getResult());
        response.setPlayerScore(aiBattle.getPlayerScore());
        response.setOpponentScore(aiBattle.getOpponentScore());
        response.setCreatedAt(aiBattle.getCreatedAt());
        response.setCompletedAt(aiBattle.getCompletedAt());
        return response;
    }
}