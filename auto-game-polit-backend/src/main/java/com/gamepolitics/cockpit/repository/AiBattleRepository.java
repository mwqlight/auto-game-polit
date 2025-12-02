package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.AiBattle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AiBattleRepository extends JpaRepository<AiBattle, Long> {
    Optional<AiBattle> findByBattleId(String battleId);
    boolean existsByBattleId(String battleId);
}