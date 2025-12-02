package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.XiangqiGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.XiangqiGameResponse;
import com.gamepolitics.cockpit.service.XiangqiGameService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/xiangqi-games")
@RequiredArgsConstructor
public class XiangqiGameController {
    
    private final XiangqiGameService xiangqiGameService;
    
    @PostMapping
    public ApiResponse<XiangqiGameResponse> createXiangqiGame(@RequestBody XiangqiGameCreateRequest request) {
        XiangqiGameResponse response = xiangqiGameService.createXiangqiGame(request);
        return ApiResponse.success("中国象棋游戏创建成功", response);
    }
    
    @GetMapping("/{gameId}")
    public ApiResponse<XiangqiGameResponse> getXiangqiGameById(@PathVariable String gameId) {
        XiangqiGameResponse response = xiangqiGameService.getXiangqiGameById(gameId);
        return ApiResponse.success(response);
    }
    
    @PostMapping("/{gameId}/move")
    public ApiResponse<XiangqiGameResponse> makeMove(
            @PathVariable String gameId,
            @RequestParam String moveNotation) {
        XiangqiGameResponse response = xiangqiGameService.makeMove(gameId, moveNotation);
        return ApiResponse.success("走子成功", response);
    }
    
    @PostMapping("/{gameId}/resign")
    public ApiResponse<XiangqiGameResponse> resignGame(
            @PathVariable String gameId,
            @RequestParam String playerId) {
        XiangqiGameResponse response = xiangqiGameService.resignGame(gameId, playerId);
        return ApiResponse.success("认输成功", response);
    }
    
    @GetMapping
    public ApiResponse<List<XiangqiGameResponse>> getAllXiangqiGames() {
        List<XiangqiGameResponse> responses = xiangqiGameService.getAllXiangqiGames();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{gameId}")
    public ApiResponse<Void> deleteXiangqiGame(@PathVariable String gameId) {
        xiangqiGameService.deleteXiangqiGame(gameId);
        return ApiResponse.success("中国象棋游戏删除成功", null);
    }
}