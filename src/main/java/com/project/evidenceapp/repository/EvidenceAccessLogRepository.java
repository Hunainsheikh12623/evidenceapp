package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.EvidenceAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EvidenceAccessLogRepository extends JpaRepository<EvidenceAccessLog, Integer> {
    List<EvidenceAccessLog> findByEvidence_EvidenceIdOrderByAccessTimeDesc(Integer evidenceId);
    List<EvidenceAccessLog> findByUser_UserIdOrderByAccessTimeDesc(Integer userId);
    List<EvidenceAccessLog> findByActionType(String actionType);
}
