package com.gamepolitics.cockpit.service.impl;

import com.gamepolitics.cockpit.dto.request.UserRegistrationRequest;
import com.gamepolitics.cockpit.dto.request.LoginRequest;
import com.gamepolitics.cockpit.dto.response.AuthResponse;
import com.gamepolitics.cockpit.dto.response.UserResponse;
import com.gamepolitics.cockpit.entity.User;
import com.gamepolitics.cockpit.exception.BusinessException;
import com.gamepolitics.cockpit.repository.UserRepository;
import com.gamepolitics.cockpit.service.UserService;
import com.gamepolitics.cockpit.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    
    @Override
    @Transactional
    public AuthResponse registerUser(UserRegistrationRequest request) {
        // 验证密码一致性
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new BusinessException("两次输入的密码不一致");
        }
        
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException("用户名已存在");
        }
        
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("邮箱已被注册");
        }
        
        // 创建新用户
        User user = new User();
        user.setUserId("user_" + UUID.randomUUID().toString().replace("-", ""));
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        // 密码加密
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setLevel(1);
        user.setExperience(0L);
        
        // 保存用户
        User savedUser = userRepository.save(user);
        
        log.info("用户注册成功: username={}, userId={}", request.getUsername(), savedUser.getUserId());
        
        // 生成JWT令牌
        String token = jwtUtil.generateToken(savedUser.getUserId(), savedUser.getUsername());
        
        // 创建认证响应
        AuthResponse authResponse = new AuthResponse();
        authResponse.setAccessToken(token);
        authResponse.setTokenType("Bearer");
        authResponse.setExpiresIn(3600L); // 令牌有效期1小时
        authResponse.setUser(convertToResponse(savedUser));
        
        return authResponse;
    }
    
    @Override
    public AuthResponse loginUser(LoginRequest request) {
        User user = null;
        
        // 根据用户名查找用户
        user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("用户不存在"));
        
        // 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException("密码错误");
        }
        
        log.info("用户登录成功: username={}, userId={}", user.getUsername(), user.getUserId());
        
        // 生成JWT令牌
        String token = jwtUtil.generateToken(user.getUserId(), user.getUsername());
        
        // 创建认证响应
        AuthResponse authResponse = new AuthResponse();
        authResponse.setAccessToken(token);
        authResponse.setTokenType("Bearer");
        authResponse.setExpiresIn(3600L); // 令牌有效期1小时
        authResponse.setUser(convertToResponse(user));
        
        return authResponse;
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 尝试按用户名查找用户
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("用户不存在: " + username));
        
        // 返回Spring Security UserDetails对象
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPasswordHash())
                .authorities(new ArrayList<>()) // 在实际应用中，可以根据用户角色设置权限
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
    
    @Override
    public UserResponse getUserById(String userId) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));
        return convertToResponse(user);
    }
    
    @Override
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("用户不存在"));
        return convertToResponse(user);
    }
    
    @Override
    @Transactional
    public UserResponse updateUserExperience(String userId, Long experienceDelta) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));
        
        // 更新经验值
        long newExperience = user.getExperience() + experienceDelta;
        user.setExperience(Math.max(0, newExperience)); // 确保经验值不为负
        
        // 根据经验值计算等级（简化算法）
        int newLevel = calculateLevel(user.getExperience());
        user.setLevel(newLevel);
        
        User updatedUser = userRepository.save(user);
        
        log.info("用户经验更新: userId={}, experienceDelta={}, newExperience={}, newLevel={}", 
                userId, experienceDelta, updatedUser.getExperience(), updatedUser.getLevel());
        
        return convertToResponse(updatedUser);
    }
    
    @Override
    public User getUserEntityById(String userId) {
        return userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));
    }
    
    /**
     * 根据经验值计算等级
     * @param experience 经验值
     * @return 等级
     */
    private int calculateLevel(long experience) {
        // 简化的等级计算算法：每1000经验升一级
        return Math.max(1, (int) (experience / 1000) + 1);
    }
    
    /**
     * 将User实体转换为UserResponse DTO
     * @param user User实体
     * @return UserResponse DTO
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setAvatarUrl(user.getAvatarUrl());
        response.setLevel(user.getLevel());
        response.setExperience(user.getExperience());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}