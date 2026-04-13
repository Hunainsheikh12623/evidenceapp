package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.CustodyHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustodyHistoryRepository extends JpaRepository<CustodyHistory, Integer> {
    List<CustodyHistory> findByEvidence_EvidenceIdOrderByTransferDateDesc(Integer evidenceId);
    List<CustodyHistory> findByOfficer_UserId(Integer officerId);
}
