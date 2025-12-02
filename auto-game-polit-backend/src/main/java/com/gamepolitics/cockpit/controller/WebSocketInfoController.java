package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.service.websocket.WebSocketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/websocket")
public class WebSocketInfoController {
    
    @Autowired
    private WebSocketService webSocketService;
    
    /**
     * 获取WebSocket连接信息
     */
    @GetMapping("/info")
    public ApiResponse<Map<String, Object>> getWebSocketInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("activeConnections", webSocketService.getActiveConnections());
        info.put("websocketEndpoint", "/ws/game");
        info.put("supportedProtocols", new String[]{"json"});
        
        return ApiResponse.success(info);
    }
    
    /**
     * 获取特定游戏的玩家统计信息
     */
    @GetMapping("/game-stats/{gameId}")
    public ApiResponse<Map<String, Object>> getGameStats(@PathVariable String gameId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("playerCount", webSocketService.getPlayerCountForGame(gameId));
        stats.put("gameId", gameId);
        
        return ApiResponse.success(stats);
    }
}