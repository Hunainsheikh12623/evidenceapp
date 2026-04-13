package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.Evidence;
import java.util.List;

public interface EvidenceService {
    Evidence createEvidence(Evidence evidence);

    Evidence getEvidenceById(Integer evidenceId);

    List<Evidence> getAllEvidence();

    Evidence updateEvidence(Integer evidenceId, Evidence evidence);

    void deleteEvidence(Integer evidenceId);

    List<Evidence> getEvidenceByCaseId(Integer caseId);

    List<Evidence> getEvidenceByStatusId(Integer statusId);

    List<Evidence> getEvidenceByLocationId(Integer locationId);

    List<Evidence> searchEvidenceByDescription(String keyword);
}
