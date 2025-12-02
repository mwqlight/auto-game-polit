package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.SnakeGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.SnakeGameResponse;
import com.gamepolitics.cockpit.entity.SnakeGame;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.SnakeGameRepository;
import com.gamepolitics.cockpit.service.SnakeGameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SnakeGameServiceImpl implements SnakeGameService {
    
    private final SnakeGameRepository snakeGameRepository;
    
    @Override
    public SnakeGameResponse createSnakeGame(SnakeGameCreateRequest request) {
        // 生成游戏ID
        String gameId = UUID.randomUUID().toString().replace("-", "");
        
        // 创建贪吃蛇游戏实体
        SnakeGame game = new SnakeGame();
        game.setGameId(gameId);
        game.setPlayerId(request.getPlayerId());
        game.setBoardWidth(request.getBoardWidth());
        game.setBoardHeight(request.getBoardHeight());
        
        // 初始化游戏状态
        initializeGameState(game);
        
        game.setGameStatus("CREATED");
        
        // 保存到数据库
        SnakeGame savedGame = snakeGameRepository.save(game);
        
        // 转换为响应DTO
        return convertToResponse(savedGame);
    }
    
    @Override
    public SnakeGameResponse getSnakeGameById(String gameId) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        return convertToResponse(game);
    }
    
    @Override
    public SnakeGameResponse changeDirection(String gameId, String direction) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        // 验证方向参数
        if (!isValidDirection(direction)) {
            throw new BusinessException("无效的方向参数");
        }
        
        // 防止反向移动
        if (isOppositeDirection(game.getDirection(), direction)) {
            throw new BusinessException("不能向相反方向移动");
        }
        
        // 更新方向
        game.setDirection(direction);
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SnakeGame savedGame = snakeGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SnakeGameResponse moveSnake(String gameId) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        // 执行移动逻辑
        moveSnakeLogic(game);
        
        // 检查游戏是否结束
        if (isGameOver(game)) {
            game.setGameStatus("GAME_OVER");
            game.setFinishedAt(LocalDateTime.now());
        }
        
        // 更新时间
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SnakeGame savedGame = snakeGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SnakeGameResponse pauseGame(String gameId) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        game.setGameStatus("PAUSED");
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SnakeGame savedGame = snakeGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SnakeGameResponse resumeGame(String gameId) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        
        // 检查游戏状态
        if (!"PAUSED".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        game.setGameStatus("IN_PROGRESS");
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SnakeGame savedGame = snakeGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public SnakeGameResponse finishGame(String gameId) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        
        // 检查游戏状态
        if (!"IN_PROGRESS".equals(game.getGameStatus()) && !"PAUSED".equals(game.getGameStatus())) {
            throw new BusinessException("游戏状态不允许进行此操作");
        }
        
        game.setGameStatus("GAME_OVER");
        game.setFinishedAt(LocalDateTime.now());
        game.setUpdatedAt(LocalDateTime.now());
        
        // 保存到数据库
        SnakeGame savedGame = snakeGameRepository.save(game);
        
        return convertToResponse(savedGame);
    }
    
    @Override
    public List<SnakeGameResponse> getAllSnakeGames() {
        return snakeGameRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteSnakeGame(String gameId) {
        SnakeGame game = snakeGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("贪吃蛇游戏不存在"));
        snakeGameRepository.delete(game);
    }
    
    // 辅助方法：转换实体到响应DTO
    private SnakeGameResponse convertToResponse(SnakeGame game) {
        SnakeGameResponse response = new SnakeGameResponse();
        response.setGameId(game.getGameId());
        response.setPlayerId(game.getPlayerId());
        response.setBoardWidth(game.getBoardWidth());
        response.setBoardHeight(game.getBoardHeight());
        response.setSnakeBody(game.getSnakeBody());
        response.setFoodPosition(game.getFoodPosition());
        response.setDirection(game.getDirection());
        response.setScore(game.getScore());
        response.setSpeed(game.getSpeed());
        response.setGameStatus(game.getGameStatus());
        response.setElapsedTime(game.getElapsedTime());
        response.setCreatedAt(game.getCreatedAt());
        response.setUpdatedAt(game.getUpdatedAt());
        response.setFinishedAt(game.getFinishedAt());
        return response;
    }
    
    // 辅助方法：初始化游戏状态
    private void initializeGameState(SnakeGame game) {
        // 初始化蛇的位置（在中间）
        int centerX = game.getBoardWidth() / 2;
        int centerY = game.getBoardHeight() / 2;
        game.setSnakeBody("[[" + centerX + "," + centerY + "]]"); // 初始长度为1
        
        // 初始化方向
        game.setDirection("RIGHT");
        
        // 初始化食物位置
        game.setFoodPosition(generateFoodPosition(game));
        
        // 初始化分数和速度
        game.setScore(0);
        game.setSpeed(1);
    }
    
    // 辅助方法：生成食物位置
    private String generateFoodPosition(SnakeGame game) {
        // 简化实现，实际应该确保食物不在蛇身上
        int maxX = game.getBoardWidth() - 1;
        int maxY = game.getBoardHeight() - 1;
        int foodX = (int) (Math.random() * maxX);
        int foodY = (int) (Math.random() * maxY);
        return "[" + foodX + "," + foodY + "]";
    }
    
    // 辅助方法：验证方向参数
    private boolean isValidDirection(String direction) {
        return "UP".equals(direction) || "DOWN".equals(direction) || 
               "LEFT".equals(direction) || "RIGHT".equals(direction);
    }
    
    // 辅助方法：判断是否为相反方向
    private boolean isOppositeDirection(String currentDirection, String newDirection) {
        return ("UP".equals(currentDirection) && "DOWN".equals(newDirection)) ||
               ("DOWN".equals(currentDirection) && "UP".equals(newDirection)) ||
               ("LEFT".equals(currentDirection) && "RIGHT".equals(newDirection)) ||
               ("RIGHT".equals(currentDirection) && "LEFT".equals(newDirection));
    }
    
    // 辅助方法：执行蛇的移动逻辑
    private void moveSnakeLogic(SnakeGame game) {
        // 这里应该实现具体的移动逻辑
        // 简化实现：仅增加分数
        game.setScore(game.getScore() + 1);
        
        // 重新生成食物位置
        game.setFoodPosition(generateFoodPosition(game));
    }
    
    // 辅助方法：检查游戏是否结束
    private boolean isGameOver(SnakeGame game) {
        // 简化实现：当分数达到100时游戏结束
        return game.getScore() >= 100;
    }
}