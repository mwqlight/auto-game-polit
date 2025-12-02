package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.XiangqiGame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface XiangqiGameRepository extends JpaRepository<XiangqiGame, Long> {
    Optional<XiangqiGame> findByGameId(String gameId);
    boolean existsByGameId(String gameId);
}