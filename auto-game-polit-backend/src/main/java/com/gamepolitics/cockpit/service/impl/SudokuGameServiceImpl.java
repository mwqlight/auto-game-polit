package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.SudokuGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.SudokuGameResponse;
import com.gamepolitics.cockpit.entity.SudokuGame;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.SudokuGameRepository;
import com.gamepolitics.cockpit.service.SudokuGameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SudokuGameServiceImpl implements SudokuGameService {
    
    private final SudokuGameRepository sudokuGameRepository;
    
    @Override
    public SudokuGameResponse createSudokuGame(SudokuGameCreateRequest request) {
        // 生成游戏ID
        String gameId = UUID.randomUUID().toString().replace("-", "");
        
        // 创建数独游戏实体
        SudokuGame game = new SudokuGame();
        game.setGameId(gameId);
        game.setPlayerId(request.getPlayerId());
        game.setDifficultyLevel(request.getDifficultyLevel());
        
        // 生成数独题目（简化实现，实际应该根据难度生成不同的题目）
        String initialPuzzle = generateInitialPuzzle(request.getDifficultyLevel());
        String solution = generateSolution(); // 简化的答案
        
        game.setInitialPuzzle(initialPuzzle);
        game.setCurrentState(initialPuzzle); // 初始状态等于题目
        game.setSolution(solution);
        game.setGameStatus("CREATED");
        
        // 保存到数据库
        SudokuGame savedGame = sudokuGameRepository.save(game);
        
        // 转换为响应DTO
        return convertToResponse(savedGame);
    }
    
    @Override
    public SudokuGameResponse getSudokuGameById(String gameId) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        return convertToResponse(game);
    }
    
    @Override
    public SudokuGameResponse makeMove(String gameId, int row, int col, int value) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus()) && !"CREATED".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        // 更新游戏状态为进行中
        if ("CREATED".equals(game.getGameStatus())) {
            game.setGameStatus("IN_PROGRESS");
        }
        
        // 这里应该实现具体的数独逻辑验证
        // 简化实现：仅更新状态和时间
        
        // 更新当前状态（简化实现）
        game.setCurrentState(updateCurrentState(game.getCurrentState(), row, col, value));
        
        // 检查是否完成
        if (isGameCompleted(game.getCurrentState(), game.getSolution())) {
            game.setGameStatus("COMPLETED");
            game.setFinishedAt(LocalDateTime.now());
        }
        
        // 更新时间
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SudokuGame savedGame = sudokuGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SudokuGameResponse useHint(String gameId) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        // 增加提示使用次数
        game.setHintsUsed(game.getHintsUsed() + 1);
        
        // 这里应该实现具体的提示逻辑
        // 简化实现：仅填充一个空格
        
        // 更新当前状态（简化实现）
        game.setCurrentState(provideHint(game.getCurrentState(), game.getSolution()));
        
        // 更新时间
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SudokuGame savedGame = sudokuGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SudokuGameResponse pauseGame(String gameId) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        game.setGameStatus("PAUSED");
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SudokuGame savedGame = sudokuGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SudokuGameResponse resumeGame(String gameId) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        
        // 检查游戏状态
        if (!"PAUSED".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        game.setGameStatus("IN_PROGRESS");
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SudokuGame savedGame = sudokuGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SudokuGameResponse finishGame(String gameId) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus()) && !"PAUSED".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        game.setGameStatus("FAILED"); // 用户主动结束视为失败
        game.setFinishedAt(LocalDateTime.now());
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SudokuGame savedGame = sudokuGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public List<SudokuGameResponse> getAllSudokuGames() {
        return sudokuGameRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteSudokuGame(String gameId) {
        SudokuGame game = sudokuGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("数独游戏不存在"));
        sudokuGameRepository.delete(game);
    }
    
    // 辅助方法：转换实体到响应DTO
    private SudokuGameResponse convertToResponse(SudokuGame game) {
        SudokuGameResponse response = new SudokuGameResponse();
        response.setGameId(game.getGameId());
        response.setPlayerId(game.getPlayerId());
        response.setInitialPuzzle(game.getInitialPuzzle());
        response.setCurrentState(game.getCurrentState());
        response.setSolution(game.getSolution());
        response.setDifficultyLevel(game.getDifficultyLevel());
        response.setGameStatus(game.getGameStatus());
        response.setElapsedTime(game.getElapsedTime());
        response.setHintsUsed(game.getHintsUsed());
        response.setMistakesMade(game.getMistakesMade());
        response.setCreatedAt(game.getCreatedAt());
        response.setUpdatedAt(game.getUpdatedAt());
        response.setFinishedAt(game.getFinishedAt());
        return response;
    }
    
    // 辅助方法：生成初始题目（简化实现）
    private String generateInitialPuzzle(String difficulty) {
        // 简化实现，实际应该根据难度生成不同的题目
        return "[[5,3,0,0,7,0,0,0,0],[6,0,0,1,9,5,0,0,0],[0,9,8,0,0,0,0,6,0],[8,0,0,0,6,0,0,0,3],[4,0,0,8,0,3,0,0,1],[7,0,0,0,2,0,0,0,6],[0,6,0,0,0,0,2,8,0],[0,0,0,4,1,9,0,0,5],[0,0,0,0,8,0,0,7,9]]";
    }
    
    // 辅助方法：生成答案（简化实现）
    private String generateSolution() {
        // 简化实现
        return "[[5,3,4,6,7,8,9,1,2],[6,7,2,1,9,5,3,4,8],[1,9,8,3,4,2,5,6,7],[8,5,9,7,6,1,4,2,3],[4,2,6,8,5,3,7,9,1],[7,1,3,9,2,4,8,5,6],[9,6,1,5,3,7,2,8,4],[2,8,7,4,1,9,6,3,5],[3,4,5,2,8,6,1,7,9]]";
    }
    
    // 辅助方法：更新当前状态（简化实现）
    private String updateCurrentState(String currentState, int row, int col, int value) {
        // 简化实现，实际应该解析JSON并更新指定位置
        return currentState;
    }
    
    // 辅助方法：检查游戏是否完成（简化实现）
    private boolean isGameCompleted(String currentState, String solution) {
        // 简化实现，实际应该比较当前状态和答案
        return false;
    }
    
    // 辅助方法：提供提示（简化实现）
    private String provideHint(String currentState, String solution) {
        // 简化实现，实际应该找到一个空格并填充正确答案
        return currentState;
    }
}