package com.simada.repo;

import com.simada.entity.Athlete;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AthleteRepo extends JpaRepository<Athlete, Long> {
    Optional<Athlete> findByTrainerIdAndNameIgnoreCase(Long trainerId, String name);
}
