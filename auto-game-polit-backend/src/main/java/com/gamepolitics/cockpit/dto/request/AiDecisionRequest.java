package com.gamepolitics.cockpit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

@Data
@Schema(description = "AI决策请求DTO")
public class AiDecisionRequest {

    @NotBlank(message = "游戏ID不能为空")
    @Schema(description = "游戏ID", example = "game-uuid-123")
    private String gameId;

    @NotBlank(message = "游戏类型不能为空")
    @Schema(description = "游戏类型", example = "xiangqi")
    private String gameType;

    @NotNull(message = "游戏状态不能为空")
    @Schema(description = "游戏状态JSON对象")
    private Object gameState;

    @Schema(description = "AI引擎类型", example = "RULE_BASED")
    private String aiEngineType;

    @Schema(description = "AI人格特征ID")
    private String personalityId;

    @Schema(description = "AI难度级别")
    private Integer difficultyLevel;

    @Schema(description = "上下文信息")
    private Map<String, Object> context;

    @Schema(description = "额外参数")
    private Object extraParams;
}