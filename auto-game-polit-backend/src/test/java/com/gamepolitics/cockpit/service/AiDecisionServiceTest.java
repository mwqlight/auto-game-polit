package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.AiDecisionRequest;
import com.gamepolitics.cockpit.dto.response.AiDecisionResponse;
import com.gamepolitics.cockpit.service.impl.BaseRuleBasedAiDecisionService;
import com.gamepolitics.cockpit.service.impl.MachineLearningAiDecisionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AiDecisionServiceTest {

    private BaseRuleBasedAiDecisionService ruleBasedAiDecisionService;
    private MachineLearningAiDecisionService mlBasedAiDecisionService;

    @BeforeEach
    public void setUp() {
        ruleBasedAiDecisionService = new BaseRuleBasedAiDecisionService();
        mlBasedAiDecisionService = new MachineLearningAiDecisionService();
    }

    @Test
    public void testRuleBasedAiDecisionForChess() {
        AiDecisionRequest request = new AiDecisionRequest();
        request.setGameId("chess_game_001");
        request.setGameType("xiangqi");
        request.setGameState("rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR");
        
        Map<String, Object> extraParams = new HashMap<>();
        extraParams.put("timeRemaining", 300);
        request.setExtraParams(extraParams);
        request.setAiEngineType("RULE_BASED");
        request.setPersonalityId("personality_aggressive_001");
        request.setDifficultyLevel(3);

        AiDecisionResponse response = ruleBasedAiDecisionService.makeDecision(request);

        assertNotNull(response);
        assertNotNull(response.getDecision());
        assertTrue(response.getConfidence() > 0.8);
        assertNotNull(response.getReasoning());
        assertTrue(response.getProcessingTimeMs() >= 0);
    }

    @Test
    public void testRuleBasedAiDecisionForSudoku() {
        AiDecisionRequest request = new AiDecisionRequest();
        request.setGameId("sudoku_game_001");
        request.setGameType("sudoku");
        request.setGameState("53..7....6..195....98....6.8...6...34..8.3..17...2...6.6....28....419..5....8..79");
        
        Map<String, Object> extraParams = new HashMap<>();
        extraParams.put("puzzleDifficulty", "MEDIUM");
        request.setExtraParams(extraParams);
        request.setAiEngineType("RULE_BASED");
        request.setPersonalityId("personality_analytical_001");
        request.setDifficultyLevel(2);

        AiDecisionResponse response = ruleBasedAiDecisionService.makeDecision(request);

        assertNotNull(response);
        assertNotNull(response.getDecision());
        assertTrue(response.getConfidence() > 0.8);
        assertNotNull(response.getReasoning());
        assertTrue(response.getProcessingTimeMs() >= 0);
    }

    @Test
    public void testRuleBasedAiDecisionForSnake() {
        AiDecisionRequest request = new AiDecisionRequest();
        request.setGameId("snake_game_001");
        request.setGameType("snake");
        request.setGameState("{\"snake\":[{\"x\":5,\"y\":5},{\"x\":4,\"y\":5},{\"x\":3,\"y\":5}],\"food\":{\"x\":10,\"y\":10},\"direction\":\"RIGHT\",\"score\":0}");
        
        Map<String, Object> extraParams = new HashMap<>();
        extraParams.put("boardWidth", 20);
        extraParams.put("boardHeight", 20);
        request.setExtraParams(extraParams);
        request.setAiEngineType("RULE_BASED");
        request.setPersonalityId("personality_caution_001");
        request.setDifficultyLevel(1);

        AiDecisionResponse response = ruleBasedAiDecisionService.makeDecision(request);

        assertNotNull(response);
        assertNotNull(response.getDecision());
        assertTrue(response.getConfidence() > 0.8);
        assertNotNull(response.getReasoning());
        assertTrue(response.getProcessingTimeMs() >= 0);
    }

    @Test
    public void testMLBasedAiDecisionForChess() {
        AiDecisionRequest request = new AiDecisionRequest();
        request.setGameId("chess_game_001");
        request.setGameType("xiangqi");
        request.setGameState("rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR");
        
        Map<String, Object> extraParams = new HashMap<>();
        extraParams.put("timeRemaining", 300);
        request.setExtraParams(extraParams);
        request.setAiEngineType("ML_BASED");
        request.setPersonalityId("personality_balanced_001");
        request.setDifficultyLevel(4);

        AiDecisionResponse response = mlBasedAiDecisionService.makeDecision(request);

        assertNotNull(response);
        assertNotNull(response.getDecision());
        assertTrue(response.getConfidence() > 0.9);
        assertNotNull(response.getReasoning());
        assertTrue(response.getProcessingTimeMs() >= 0);
    }

    @Test
    public void testMLBasedAiDecisionForSudoku() {
        AiDecisionRequest request = new AiDecisionRequest();
        request.setGameId("sudoku_game_001");
        request.setGameType("sudoku");
        request.setGameState("53..7....6..195....98....6.8...6...34..8.3..17...2...6.6....28....419..5....8..79");
        
        Map<String, Object> extraParams = new HashMap<>();
        extraParams.put("puzzleDifficulty", "MEDIUM");
        request.setExtraParams(extraParams);
        request.setAiEngineType("ML_BASED");
        request.setPersonalityId("personality_methodical_001");
        request.setDifficultyLevel(3);

        AiDecisionResponse response = mlBasedAiDecisionService.makeDecision(request);

        assertNotNull(response);
        assertNotNull(response.getDecision());
        assertTrue(response.getConfidence() > 0.9);
        assertNotNull(response.getReasoning());
        assertTrue(response.getProcessingTimeMs() >= 0);
    }

    @Test
    public void testMLBasedAiDecisionForSnake() {
        AiDecisionRequest request = new AiDecisionRequest();
        request.setGameId("snake_game_001");
        request.setGameType("snake");
        request.setGameState("{\"snake\":[{\"x\":5,\"y\":5},{\"x\":4,\"y\":5},{\"x\":3,\"y\":5}],\"food\":{\"x\":10,\"y\":10},\"direction\":\"RIGHT\",\"score\":0}");
        
        Map<String, Object> extraParams = new HashMap<>();
        extraParams.put("boardWidth", 20);
        extraParams.put("boardHeight", 20);
        request.setExtraParams(extraParams);
        request.setAiEngineType("ML_BASED");
        request.setPersonalityId("personality_adaptive_001");
        request.setDifficultyLevel(2);

        AiDecisionResponse response = mlBasedAiDecisionService.makeDecision(request);

        assertNotNull(response);
        assertNotNull(response.getDecision());
        assertTrue(response.getConfidence() > 0.9);
        assertNotNull(response.getReasoning());
        assertTrue(response.getProcessingTimeMs() >= 0);
    }
}