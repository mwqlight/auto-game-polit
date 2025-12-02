package com.gamepolitics.cockpit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SudokuGameResponse {
    private String gameId;
    private String playerId;
    private String initialPuzzle; // JSON格式存储初始数独题目
    private String currentState; // JSON格式存储当前状态
    private String solution; // JSON格式存储答案
    private String difficultyLevel; // EASY, MEDIUM, HARD, EXPERT
    private String gameStatus; // CREATED, IN_PROGRESS, PAUSED, COMPLETED, FAILED
    private Long elapsedTime; // 已用时间（秒）
    private Integer hintsUsed; // 使用的提示次数
    private Integer mistakesMade; // 犯错次数
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime finishedAt;
}