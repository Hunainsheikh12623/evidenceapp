package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.Evidence;
import com.project.evidenceapp.repository.EvidenceRepository;
import com.project.evidenceapp.service.EvidenceService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvidenceServiceImpl implements EvidenceService {

    private final EvidenceRepository evidenceRepository;

    @Override
    public Evidence createEvidence(Evidence evidence) {
        return evidenceRepository.save(evidence);
    }

    @Override
    public Evidence getEvidenceById(Integer evidenceId) {
        return evidenceRepository.findById(evidenceId)
                .orElseThrow(() -> new EntityNotFoundException("Evidence not found with id: " + evidenceId));
    }

    @Override
    public List<Evidence> getAllEvidence() {
        return evidenceRepository.findAll();
    }

    @Override
    public Evidence updateEvidence(Integer evidenceId, Evidence evidence) {
        Evidence existing = getEvidenceById(evidenceId);
        existing.setCaseEntity(evidence.getCaseEntity());
        existing.setDescription(evidence.getDescription());
        existing.setDateCollected(evidence.getDateCollected());
        existing.setStatus(evidence.getStatus());
        existing.setLocation(evidence.getLocation());
        return evidenceRepository.save(existing);
    }

    @Override
    public void deleteEvidence(Integer evidenceId) {
        Evidence existing = getEvidenceById(evidenceId);
        evidenceRepository.delete(existing);
    }

    @Override
    public List<Evidence> getEvidenceByCaseId(Integer caseId) {
        return evidenceRepository.findByCaseEntity_CaseId(caseId);
    }

    @Override
    public List<Evidence> getEvidenceByStatusId(Integer statusId) {
        return evidenceRepository.findByStatus_StatusId(statusId);
    }

    @Override
    public List<Evidence> getEvidenceByLocationId(Integer locationId) {
        return evidenceRepository.findByLocation_LocationId(locationId);
    }

    @Override
    public List<Evidence> searchEvidenceByDescription(String keyword) {
        return evidenceRepository.searchByDescription(keyword);
    }
}
