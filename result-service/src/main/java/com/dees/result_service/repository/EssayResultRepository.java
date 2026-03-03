package com.dees.result_service.repository;

import com.dees.result_service.entity.EssayResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EssayResultRepository extends JpaRepository<EssayResult, UUID> {

    Optional<EssayResult> findByEssayId(String essayId);
}