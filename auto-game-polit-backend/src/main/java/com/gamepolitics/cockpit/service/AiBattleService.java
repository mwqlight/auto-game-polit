package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiBattleCreateRequest;
import com.gamepolitics.cockpit.dto.response.AiBattleResponse;
import java.util.List;

public interface AiBattleService {
    AiBattleResponse createAiBattle(AiBattleCreateRequest request);
    AiBattleResponse getAiBattleById(String battleId);
    List<AiBattleResponse> getAllAiBattles();
    void deleteAiBattle(String battleId);
}