package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.SnakeGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.SnakeGameResponse;

import java.util.List;

public interface SnakeGameService {
    SnakeGameResponse createSnakeGame(SnakeGameCreateRequest request);
    SnakeGameResponse getSnakeGameById(String gameId);
    SnakeGameResponse changeDirection(String gameId, String direction);
    SnakeGameResponse moveSnake(String gameId);
    SnakeGameResponse pauseGame(String gameId);
    SnakeGameResponse resumeGame(String gameId);
    SnakeGameResponse finishGame(String gameId);
    List<SnakeGameResponse> getAllSnakeGames();
    void deleteSnakeGame(String gameId);
}