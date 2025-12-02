package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.SudokuGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.SudokuGameResponse;
import com.gamepolitics.cockpit.service.SudokuGameService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sudoku-games")
@RequiredArgsConstructor
public class SudokuGameController {
    
    private final SudokuGameService sudokuGameService;
    
    @PostMapping
    public ApiResponse<SudokuGameResponse> createSudokuGame(@RequestBody SudokuGameCreateRequest request) {
        SudokuGameResponse response = sudokuGameService.createSudokuGame(request);
        return ApiResponse.success("数独游戏创建成功", response);
    }
    
    @GetMapping("/{gameId}")
    public ApiResponse<SudokuGameResponse> getSudokuGameById(@PathVariable String gameId) {
        SudokuGameResponse response = sudokuGameService.getSudokuGameById(gameId);
        return ApiResponse.success(response);
    }
    
    @PostMapping("/{gameId}/move")
    public ApiResponse<SudokuGameResponse> makeMove(
            @PathVariable String gameId,
            @RequestParam int row,
            @RequestParam int col,
            @RequestParam int value) {
        SudokuGameResponse response = sudokuGameService.makeMove(gameId, row, col, value);
        return ApiResponse.success("走子成功", response);
    }
    
    @PostMapping("/{gameId}/hint")
    public ApiResponse<SudokuGameResponse> useHint(@PathVariable String gameId) {
        SudokuGameResponse response = sudokuGameService.useHint(gameId);
        return ApiResponse.success("提示使用成功", response);
    }
    
    @PostMapping("/{gameId}/pause")
    public ApiResponse<SudokuGameResponse> pauseGame(@PathVariable String gameId) {
        SudokuGameResponse response = sudokuGameService.pauseGame(gameId);
        return ApiResponse.success("游戏暂停成功", response);
    }
    
    @PostMapping("/{gameId}/resume")
    public ApiResponse<SudokuGameResponse> resumeGame(@PathVariable String gameId) {
        SudokuGameResponse response = sudokuGameService.resumeGame(gameId);
        return ApiResponse.success("游戏恢复成功", response);
    }
    
    @PostMapping("/{gameId}/finish")
    public ApiResponse<SudokuGameResponse> finishGame(@PathVariable String gameId) {
        SudokuGameResponse response = sudokuGameService.finishGame(gameId);
        return ApiResponse.success("游戏结束成功", response);
    }
    
    @GetMapping
    public ApiResponse<List<SudokuGameResponse>> getAllSudokuGames() {
        List<SudokuGameResponse> responses = sudokuGameService.getAllSudokuGames();
        return ApiResponse.success(responses);
    }
    
    @DeleteMapping("/{gameId}")
    public ApiResponse<Void> deleteSudokuGame(@PathVariable String gameId) {
        sudokuGameService.deleteSudokuGame(gameId);
        return ApiResponse.success("数独游戏删除成功", null);
    }
}