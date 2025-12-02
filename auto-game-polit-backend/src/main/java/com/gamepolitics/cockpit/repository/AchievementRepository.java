package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    Optional<Achievement> findByAchievementId(String achievementId);
    boolean existsByAchievementId(String achievementId);
    List<Achievement> findByCategory(String category);
    List<Achievement> findAllByOrderByPointsAsc();
}