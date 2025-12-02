package com.gamepolitics.cockpit.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "用户信息响应DTO")
public class UserResponse {
    
    @Schema(description = "用户ID", example = "user_1234567890")
    private String userId;
    
    @Schema(description = "用户名", example = "gameplayer123")
    private String username;
    
    @Schema(description = "邮箱地址", example = "player@example.com")
    private String email;
    
    @Schema(description = "头像URL", example = "https://example.com/avatar.jpg")
    private String avatarUrl;
    
    @Schema(description = "用户等级", example = "5")
    private Integer level;
    
    @Schema(description = "用户经验", example = "1500")
    private Long experience;
    
    @Schema(description = "创建时间")
    private LocalDateTime createdAt;
    
    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}