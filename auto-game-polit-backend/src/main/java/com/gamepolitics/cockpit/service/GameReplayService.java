package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.GameReplayCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameReplayResponse;

import java.util.List;

public interface GameReplayService {
    GameReplayResponse createGameReplay(GameReplayCreateRequest request);
    GameReplayResponse getGameReplayById(String replayId);
    GameReplayResponse getGameReplayBySessionId(String sessionId);
    List<GameReplayResponse> getAllGameReplays();
    void deleteGameReplay(String replayId);
}