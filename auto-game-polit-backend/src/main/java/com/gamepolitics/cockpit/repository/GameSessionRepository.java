package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameSessionRepository extends JpaRepository<GameSession, Long> {
    Optional<GameSession> findBySessionId(String sessionId);
    boolean existsBySessionId(String sessionId);
}