package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.AiDifficultySetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AiDifficultySettingRepository extends JpaRepository<AiDifficultySetting, Long> {
    Optional<AiDifficultySetting> findByDifficultyId(String difficultyId);
    boolean existsByDifficultyId(String difficultyId);
    List<AiDifficultySetting> findByGameId(String gameId);
    Optional<AiDifficultySetting> findByGameIdAndLevel(String gameId, Integer level);
}