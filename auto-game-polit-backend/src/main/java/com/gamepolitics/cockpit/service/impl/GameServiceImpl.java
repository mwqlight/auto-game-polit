package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.GameCreateRequest;
import com.gamepolitics.cockpit.dto.response.GameResponse;
import com.gamepolitics.cockpit.entity.Game;
import com.gamepolitics.cockpit.repository.GameRepository;
import com.gamepolitics.cockpit.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameServiceImpl implements GameService {

    @Autowired
    private GameRepository gameRepository;

    @Override
    public GameResponse createGame(GameCreateRequest request) {
        // Check if game already exists
        if (gameRepository.existsByGameId(request.getGameId())) {
            throw new RuntimeException("Game with ID " + request.getGameId() + " already exists");
        }

        // Convert DTO to Entity
        Game game = new Game();
        game.setGameId(request.getGameId());
        game.setName(request.getName());
        game.setDescription(request.getDescription());
        game.setCategory(request.getCategory());
        game.setTags(request.getTags());
        game.setMinPlayers(request.getMinPlayers());
        game.setMaxPlayers(request.getMaxPlayers());
        game.setEstimatedDuration(request.getEstimatedDuration());
        game.setDifficulty(request.getDifficulty());
        game.setRating(request.getRating());
        game.setPlayCount(request.getPlayCount());
        game.setThumbnailUrl(request.getThumbnailUrl());
        game.setStatus("ACTIVE"); // 默认状态为激活
        
        // Save to database
        Game savedGame = gameRepository.save(game);

        // Convert Entity to Response DTO
        return convertToResponse(savedGame);
    }

    @Override
    public GameResponse getGameById(String gameId) {
        Game game = gameRepository.findByGameId(gameId)
                .orElseThrow(() -> new RuntimeException("Game with ID " + gameId + " not found"));
        return convertToResponse(game);
    }

    @Override
    public List<GameResponse> getAllGames() {
        return gameRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<GameResponse> getHotGames() {
        return gameRepository.findTop10ByOrderByPlayCountDesc().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<GameResponse> getLatestGames() {
        return gameRepository.findTop10ByOrderByCreatedAtDesc().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteGame(String gameId) {
        Game game = gameRepository.findByGameId(gameId)
                .orElseThrow(() -> new RuntimeException("Game with ID " + gameId + " not found"));
        gameRepository.delete(game);
    }

    private GameResponse convertToResponse(Game game) {
        GameResponse response = new GameResponse();
        response.setGameId(game.getGameId());
        response.setName(game.getName());
        response.setDescription(game.getDescription());
        response.setCategory(game.getCategory());
        response.setTags(game.getTags());
        response.setMinPlayers(game.getMinPlayers());
        response.setMaxPlayers(game.getMaxPlayers());
        response.setEstimatedDuration(game.getEstimatedDuration());
        response.setStatus(game.getStatus());
        response.setDifficulty(game.getDifficulty());
        response.setRating(game.getRating());
        response.setPlayCount(game.getPlayCount());
        response.setThumbnailUrl(game.getThumbnailUrl());
        response.setCreatedAt(game.getCreatedAt());
        return response;
    }
}