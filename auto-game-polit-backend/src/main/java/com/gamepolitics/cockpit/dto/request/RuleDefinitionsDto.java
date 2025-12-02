package com.gamepolitics.cockpit.dto.request;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class RuleDefinitionsDto {
    private Map<String, Integer> boardSize;
    private List<PieceDto> pieces;
    private List<SpecialRuleDto> specialRules;
    private List<WinConditionDto> winConditions;
}