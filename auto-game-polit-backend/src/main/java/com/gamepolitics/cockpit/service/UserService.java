package com.gamepolitics.cockpit.service;

import com.gamepolitics.cockpit.dto.request.UserRegistrationRequest;
import com.gamepolitics.cockpit.dto.request.LoginRequest;
import com.gamepolitics.cockpit.dto.response.AuthResponse;
import com.gamepolitics.cockpit.dto.response.UserResponse;
import com.gamepolitics.cockpit.entity.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    
    /**
     * 用户注册
     * @param request 注册请求DTO
     * @return 认证响应DTO（包含访问令牌和用户信息）
     */
    AuthResponse registerUser(UserRegistrationRequest request);
    
    /**
     * 用户登录
     * @param request 登录请求DTO
     * @return 认证响应DTO
     */
    AuthResponse loginUser(LoginRequest request);
    
    /**
     * 根据用户ID获取用户信息
     * @param userId 用户ID
     * @return 用户信息响应DTO
     */
    UserResponse getUserById(String userId);
    
    /**
     * 根据邮箱获取用户信息
     * @param email 用户邮箱
     * @return 用户信息响应DTO
     */
    UserResponse getUserByEmail(String email);
    
    /**
     * 更新用户经验
     * @param userId 用户ID
     * @param experienceDelta 经验变化值
     * @return 更新后的用户信息响应DTO
     */
    UserResponse updateUserExperience(String userId, Long experienceDelta);
    
    /**
     * 根据用户ID获取用户实体
     * @param userId 用户ID
     * @return 用户实体
     */
    User getUserEntityById(String userId);
    
    /**
     * 根据用户名加载用户详情
     * @param username 用户名
     * @return 用户详情
     */
    UserDetails loadUserByUsername(String username);
}