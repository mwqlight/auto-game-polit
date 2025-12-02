package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.PlayerAchievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerAchievementRepository extends JpaRepository<PlayerAchievement, Long> {
    List<PlayerAchievement> findByUserId(String userId);
    Optional<PlayerAchievement> findByUserIdAndAchievementId(String userId, String achievementId);
    List<PlayerAchievement> findByUserIdOrderByEarnedAtDesc(String userId);
    boolean existsByUserIdAndAchievementId(String userId, String achievementId);
}