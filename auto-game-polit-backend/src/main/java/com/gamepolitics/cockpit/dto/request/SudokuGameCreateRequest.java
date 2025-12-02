package com.gamepolitics.cockpit.dto.request;

import lombok.Data;

@Data
public class SudokuGameCreateRequest {
    private String playerId;
    private String difficultyLevel; // EASY, MEDIUM, HARD, EXPERT
}