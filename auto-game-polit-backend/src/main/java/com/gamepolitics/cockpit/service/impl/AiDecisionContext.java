package com.gamepolitics.cockpit.service.impl;

import lombok.Data;
import java.util.HashMap;
import java.util.Map;

@Data
public class AiDecisionContext {
    private String gameId;
    private String currentPlayerId;
    private String gameState;
    private Map<String, Object> contextVariables;
    private String aiEngineType;
    private int difficultyLevel;
    
    public AiDecisionContext() {
        this.contextVariables = new HashMap<>();
    }
    
    public void addContextVariable(String key, Object value) {
        this.contextVariables.put(key, value);
    }
    
    public Object getContextVariable(String key) {
        return this.contextVariables.get(key);
    }
}