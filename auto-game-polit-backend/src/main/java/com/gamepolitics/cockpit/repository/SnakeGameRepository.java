package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.SnakeGame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SnakeGameRepository extends JpaRepository<SnakeGame, Long> {
    Optional<SnakeGame> findByGameId(String gameId);
    boolean existsByGameId(String gameId);
}