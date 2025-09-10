package com.simada.repo;

import com.simada.entity.ImportFile;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ImportFileRepo extends JpaRepository<ImportFile, Long> {
    boolean existsByTrainerIdAndSha256(Long trainerId, String sha256);
}
