package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    Optional<Game> findByGameId(String gameId);
    boolean existsByGameId(String gameId);
    
    // 获取热门游戏（按游玩次数降序排列）
    List<Game> findTop10ByOrderByPlayCountDesc();
    
    // 获取最新游戏（按创建时间降序排列）
    List<Game> findTop10ByOrderByCreatedAtDesc();
}