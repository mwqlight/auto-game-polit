package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.LeaderboardEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LeaderboardEntryRepository extends JpaRepository<LeaderboardEntry, Long> {
    Optional<LeaderboardEntry> findByLeaderboardIdAndUserId(String leaderboardId, String userId);
    List<LeaderboardEntry> findByLeaderboardIdOrderByRankAsc(String leaderboardId);
    List<LeaderboardEntry> findByLeaderboardIdOrderByScoreDesc(String leaderboardId);
    
    @Query("SELECT e FROM LeaderboardEntry e WHERE e.leaderboardId = ?1 ORDER BY e.score DESC LIMIT ?2")
    List<LeaderboardEntry> findTopEntriesByLeaderboardId(String leaderboardId, int limit);
    
    boolean existsByLeaderboardIdAndUserId(String leaderboardId, String userId);
}