package com.gamepolitics.cockpit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "用户登录请求DTO")
public class UserLoginRequest {
    
    @Schema(description = "用户名或邮箱", example = "gameplayer123 或 player@example.com")
    @NotBlank(message = "用户名或邮箱不能为空")
    private String identifier;
    
    @Schema(description = "密码", example = "SecurePass123!")
    @NotBlank(message = "密码不能为空")
    private String password;
}