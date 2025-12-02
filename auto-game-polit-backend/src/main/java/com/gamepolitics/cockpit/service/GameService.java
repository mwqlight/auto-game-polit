package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.GameCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameResponse;

import java.util.List;

public interface GameService {
    GameResponse createGame(GameCreateRequest request);
    GameResponse getGameById(String gameId);
    List<GameResponse> getAllGames();
    List<GameResponse> getHotGames(); // 获取热门游戏
    List<GameResponse> getLatestGames(); // 获取最新游戏
    void deleteGame(String gameId);
}