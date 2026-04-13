package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.CourtSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourtSubmissionRepository extends JpaRepository<CourtSubmission, Integer> {
    List<CourtSubmission> findByEvidence_EvidenceId(Integer evidenceId);
    List<CourtSubmission> findByCourtNameContainingIgnoreCase(String courtName);
}
