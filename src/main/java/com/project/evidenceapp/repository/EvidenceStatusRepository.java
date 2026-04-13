package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.EvidenceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EvidenceStatusRepository extends JpaRepository<EvidenceStatus, Integer> {
    Optional<EvidenceStatus> findByStatusName(String statusName);
}
