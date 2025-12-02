package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.GameRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameRuleRepository extends JpaRepository<GameRule, Long> {
    Optional<GameRule> findByRuleId(String ruleId);
    boolean existsByRuleId(String ruleId);
    Optional<GameRule> findByGameIdAndIsActiveTrue(String gameId);
}