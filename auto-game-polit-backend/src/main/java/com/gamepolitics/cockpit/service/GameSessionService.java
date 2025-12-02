package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.GameSessionCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameSessionResponse;

import java.util.List;

public interface GameSessionService {
    GameSessionResponse createGameSession(GameSessionCreateRequest request);
    GameSessionResponse getGameSessionById(String sessionId);
    GameSessionResponse updateGameState(String sessionId, String newState);
    GameSessionResponse finishGameSession(String sessionId, String winnerId);
    List<GameSessionResponse> getAllGameSessions();
    void deleteGameSession(String sessionId);
}