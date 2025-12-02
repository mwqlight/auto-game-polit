package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.Leaderboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    Optional<Leaderboard> findByLeaderboardId(String leaderboardId);
    boolean existsByLeaderboardId(String leaderboardId);
    List<Leaderboard> findByGameId(String gameId);
    List<Leaderboard> findByPeriod(String period);
}