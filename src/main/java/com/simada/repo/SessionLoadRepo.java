package com.simada.repo;

import com.simada.entity.SessionLoad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionLoadRepo extends JpaRepository<SessionLoad, Long> {
    Optional<SessionLoad> findBySessionId(Long sessionId);
}
