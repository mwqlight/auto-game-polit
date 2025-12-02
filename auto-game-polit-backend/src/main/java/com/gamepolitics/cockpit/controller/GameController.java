package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.GameCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.GameResponse;
import com.gamepolitics.cockpit.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameService gameService;

    @PostMapping
    public ApiResponse<GameResponse> createGame(@RequestBody GameCreateRequest request) {
        GameResponse response = gameService.createGame(request);
        return ApiResponse.success(response);
    }

    @GetMapping("/{gameId}")
    public ApiResponse<GameResponse> getGameById(@PathVariable String gameId) {
        GameResponse response = gameService.getGameById(gameId);
        return ApiResponse.success(response);
    }

    @GetMapping
    public ApiResponse<List<GameResponse>> getAllGames() {
        List<GameResponse> games = gameService.getAllGames();
        return ApiResponse.success(games);
    }
    
    @GetMapping("/hot")
    public ApiResponse<List<GameResponse>> getHotGames() {
        List<GameResponse> games = gameService.getHotGames();
        return ApiResponse.success(games);
    }
    
    @GetMapping("/latest")
    public ApiResponse<List<GameResponse>> getLatestGames() {
        List<GameResponse> games = gameService.getLatestGames();
        return ApiResponse.success(games);
    }

    @DeleteMapping("/{gameId}")
    public ApiResponse<Void> deleteGame(@PathVariable String gameId) {
        gameService.deleteGame(gameId);
        return ApiResponse.success(null);
    }
}