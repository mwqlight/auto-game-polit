package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.XiangqiGameCreateRequest;
import com.gamepolitics.cockpit.dto.response.XiangqiGameResponse;
import com.gamepolitics.cockpit.entity.XiangqiGame;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.XiangqiGameRepository;
import com.gamepolitics.cockpit.service.XiangqiGameService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class XiangqiGameServiceImpl implements XiangqiGameService {
    
    private final XiangqiGameRepository xiangqiGameRepository;
    
    @Override
    public XiangqiGameResponse createXiangqiGame(XiangqiGameCreateRequest request) {
        XiangqiGame xiangqiGame = new XiangqiGame();
        xiangqiGame.setGameId(UUID.randomUUID().toString());
        xiangqiGame.setRedPlayerId(request.getRedPlayerId());
        xiangqiGame.setBlackPlayerId(request.getBlackPlayerId());
        
        // 初始化游戏状态已在实体类中处理
        
        XiangqiGame savedGame = xiangqiGameRepository.save(xiangqiGame);
        return convertToResponse(savedGame);
    }
    
    @Override
    public XiangqiGameResponse getXiangqiGameById(String gameId) {
        XiangqiGame xiangqiGame = xiangqiGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("中国象棋游戏不存在"));
        return convertToResponse(xiangqiGame);
    }
    
    @Override
    public XiangqiGameResponse makeMove(String gameId, String moveNotation) {
        XiangqiGame xiangqiGame = xiangqiGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("中国象棋游戏不存在"));
        
        // 这里应该实现具体的走子逻辑
        // 为演示目的，我们只是简单地更新游戏状态
        
        // 验证是否是当前玩家的回合
        // 这里省略具体实现
        
        // 更新移动历史
        String moveHistory = xiangqiGame.getMoveHistory();
        if (moveHistory == null) {
            moveHistory = moveNotation;
        } else {
            moveHistory += "," + moveNotation;
        }
        xiangqiGame.setMoveHistory(moveHistory);
        
        // 切换回合
        xiangqiGame.setCurrentTurn("RED".equals(xiangqiGame.getCurrentTurn()) ? "BLACK" : "RED");
        
        // 更新时间
        xiangqiGame.setUpdatedAt(LocalDateTime.now());
        
        XiangqiGame updatedGame = xiangqiGameRepository.save(xiangqiGame);
        return convertToResponse(updatedGame);
    }
    
    @Override
    public XiangqiGameResponse resignGame(String gameId, String playerId) {
        XiangqiGame xiangqiGame = xiangqiGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("中国象棋游戏不存在"));
        
        // 设置赢家（对手获胜）
        if (playerId.equals(xiangqiGame.getRedPlayerId())) {
            xiangqiGame.setWinnerId(xiangqiGame.getBlackPlayerId());
        } else if (playerId.equals(xiangqiGame.getBlackPlayerId())) {
            xiangqiGame.setWinnerId(xiangqiGame.getRedPlayerId());
        } else {
            throw new BusinessException("玩家不在游戏中");
        }
        
        xiangqiGame.setGameStatus("RESIGNED");
        xiangqiGame.setFinishedAt(LocalDateTime.now());
        xiangqiGame.setUpdatedAt(LocalDateTime.now());
        
        XiangqiGame updatedGame = xiangqiGameRepository.save(xiangqiGame);
        return convertToResponse(updatedGame);
    }
    
    @Override
    public List<XiangqiGameResponse> getAllXiangqiGames() {
        return xiangqiGameRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteXiangqiGame(String gameId) {
        XiangqiGame xiangqiGame = xiangqiGameRepository.findByGameId(gameId)
                .orElseThrow(() -> new BusinessException("中国象棋游戏不存在"));
        xiangqiGameRepository.delete(xiangqiGame);
    }
    
    private XiangqiGameResponse convertToResponse(XiangqiGame xiangqiGame) {
        XiangqiGameResponse response = new XiangqiGameResponse();
        response.setGameId(xiangqiGame.getGameId());
        response.setRedPlayerId(xiangqiGame.getRedPlayerId());
        response.setBlackPlayerId(xiangqiGame.getBlackPlayerId());
        response.setCurrentFen(xiangqiGame.getCurrentFen());
        response.setMoveHistory(xiangqiGame.getMoveHistory());
        response.setGameStatus(xiangqiGame.getGameStatus());
        response.setCurrentTurn(xiangqiGame.getCurrentTurn());
        response.setWinnerId(xiangqiGame.getWinnerId());
        response.setCreatedAt(xiangqiGame.getCreatedAt());
        response.setUpdatedAt(xiangqiGame.getUpdatedAt());
        response.setFinishedAt(xiangqiGame.getFinishedAt());
        return response;
    }
}