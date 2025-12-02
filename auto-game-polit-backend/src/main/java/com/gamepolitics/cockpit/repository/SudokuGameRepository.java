package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.SudokuGame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SudokuGameRepository extends JpaRepository<SudokuGame, Long> {
    Optional<SudokuGame> findByGameId(String gameId);
    boolean existsByGameId(String gameId);
}