package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.GameReplay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameReplayRepository extends JpaRepository<GameReplay, Long> {
    Optional<GameReplay> findByReplayId(String replayId);
    boolean existsByReplayId(String replayId);
    Optional<GameReplay> findBySessionId(String sessionId);
}