package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.EvidenceStatus;
import java.util.List;

public interface EvidenceStatusService {
    EvidenceStatus createEvidenceStatus(EvidenceStatus evidenceStatus);

    EvidenceStatus getEvidenceStatusById(Integer statusId);

    EvidenceStatus getEvidenceStatusByName(String statusName);

    List<EvidenceStatus> getAllEvidenceStatuses();

    EvidenceStatus updateEvidenceStatus(Integer statusId, EvidenceStatus evidenceStatus);

    void deleteEvidenceStatus(Integer statusId);
}
