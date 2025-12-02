package com.gamepolitics.cockpit.controller;

import com.gamepolitics.cockpit.dto.request.UserRegistrationRequest;
import com.gamepolitics.cockpit.dto.request.LoginRequest;
import com.gamepolitics.cockpit.dto.response.ApiResponse;
import com.gamepolitics.cockpit.dto.response.AuthResponse;
import com.gamepolitics.cockpit.dto.response.UserResponse;
import com.gamepolitics.cockpit.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "用户管理", description = "用户注册、登录、信息查询等接口")
public class UserController {
    
    private final UserService userService;
    
    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "注册新用户")
    public ApiResponse<AuthResponse> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
        log.info("收到用户注册请求: username={}", request.getUsername());
        AuthResponse response = userService.registerUser(request);
        return ApiResponse.success("用户注册成功", response);
    }
    
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户登录接口，验证用户凭据并返回认证响应DTO")
    public ApiResponse<AuthResponse> loginUser(@Valid @RequestBody LoginRequest request) {
        log.info("收到用户登录请求: identifier={}", request.getUsername());
        AuthResponse authResponse = userService.loginUser(request);
        return ApiResponse.success(authResponse);
    }
    
    @GetMapping("/{userId}")
    @Operation(summary = "获取用户信息", description = "根据用户ID获取用户详细信息")
    public ApiResponse<UserResponse> getUserById(@PathVariable String userId) {
        log.info("收到获取用户信息请求: userId={}", userId);
        UserResponse response = userService.getUserById(userId);
        return ApiResponse.success(response);
    }
    
    @GetMapping("/email/{email}")
    @Operation(summary = "根据邮箱获取用户信息", description = "根据用户邮箱获取用户详细信息")
    public ApiResponse<UserResponse> getUserByEmail(@PathVariable String email) {
        log.info("收到根据邮箱获取用户信息请求: email={}", email);
        UserResponse response = userService.getUserByEmail(email);
        return ApiResponse.success(response);
    }
    
    @PatchMapping("/{userId}/experience")
    @Operation(summary = "更新用户经验", description = "更新用户经验值和等级")
    public ApiResponse<UserResponse> updateUserExperience(
            @PathVariable String userId,
            @RequestParam Long experienceDelta) {
        log.info("收到更新用户经验请求: userId={}, experienceDelta={}", userId, experienceDelta);
        UserResponse response = userService.updateUserExperience(userId, experienceDelta);
        return ApiResponse.success("经验更新成功", response);
    }
}