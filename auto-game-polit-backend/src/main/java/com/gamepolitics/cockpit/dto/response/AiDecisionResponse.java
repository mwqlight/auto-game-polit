package com.gamepolitics.cockpit.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "AI决策响应DTO")
public class AiDecisionResponse {
    @Schema(description = "AI决策结果", example = "e2e4")
    private String decision;

    @Schema(description = "置信度(0-1)", example = "0.85")
    private double confidence;

    @Schema(description = "决策推理过程")
    private String reasoning;

    @Schema(description = "处理时间(毫秒)", example = "150")
    private long processingTimeMs;

    @Schema(description = "附加信息")
    private Object additionalInfo;
}