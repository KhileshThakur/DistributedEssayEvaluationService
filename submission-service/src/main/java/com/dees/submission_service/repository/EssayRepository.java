package com.dees.submission_service.repository;

import com.dees.submission_service.entity.Essay;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EssayRepository extends JpaRepository<Essay,UUID> {

    Optional<Essay> findByEssayId(String essayId);
}
