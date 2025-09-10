package com.simada.repo;

import com.simada.entity.SessionMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionMetricsRepo extends JpaRepository<SessionMetrics, Long> {
    Optional<SessionMetrics> findBySessionId(Long sessionId);
}
