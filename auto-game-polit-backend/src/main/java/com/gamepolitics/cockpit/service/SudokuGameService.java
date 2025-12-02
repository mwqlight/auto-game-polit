package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.SudokuGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.SudokuGameResponse;

import java.util.List;

public interface SudokuGameService {
    SudokuGameResponse createSudokuGame(SudokuGameCreateRequest request);
    SudokuGameResponse getSudokuGameById(String gameId);
    SudokuGameResponse makeMove(String gameId, int row, int col, int value);
    SudokuGameResponse useHint(String gameId);
    SudokuGameResponse pauseGame(String gameId);
    SudokuGameResponse resumeGame(String gameId);
    SudokuGameResponse finishGame(String gameId);
    List<SudokuGameResponse> getAllSudokuGames();
    void deleteSudokuGame(String gameId);
}