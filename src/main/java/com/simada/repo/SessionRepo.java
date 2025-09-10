package com.simada.repo;

import com.simada.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Optional;

public interface SessionRepo extends JpaRepository<Session, Long> {
    Optional<Session> findByAthleteIdAndSessionDate(Long athleteId, LocalDate sessionDate);
}
