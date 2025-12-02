package com.gamepolitics.cockpit.repository;

import com.gamepolitics.cockpit.entity.AiPersonality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AiPersonalityRepository extends JpaRepository<AiPersonality, Long> {
    Optional<AiPersonality> findByPersonalityId(String personalityId);
    boolean existsByPersonalityId(String personalityId);
}