package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.AiEngine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AiEngineRepository extends JpaRepository<AiEngine, Long> {
    Optional<AiEngine> findByEngineId(String engineId);
    boolean existsByEngineId(String engineId);
}