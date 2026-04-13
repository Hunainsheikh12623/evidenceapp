package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.CaseAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CaseAssignmentRepository extends JpaRepository<CaseAssignment, Integer> {
    List<CaseAssignment> findByCaseEntity_CaseId(Integer caseId);
    List<CaseAssignment> findByOfficer_UserId(Integer officerId);
    boolean existsByCaseEntity_CaseIdAndOfficer_UserId(Integer caseId, Integer officerId);
}
