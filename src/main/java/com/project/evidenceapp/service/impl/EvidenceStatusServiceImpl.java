package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.EvidenceStatus;
import com.project.evidenceapp.repository.EvidenceStatusRepository;
import com.project.evidenceapp.service.EvidenceStatusService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvidenceStatusServiceImpl implements EvidenceStatusService {

    private final EvidenceStatusRepository evidenceStatusRepository;

    @Override
    public EvidenceStatus createEvidenceStatus(EvidenceStatus evidenceStatus) {
        return evidenceStatusRepository.save(evidenceStatus);
    }

    @Override
    public EvidenceStatus getEvidenceStatusById(Integer statusId) {
        return evidenceStatusRepository.findById(statusId)
                .orElseThrow(() -> new EntityNotFoundException("Evidence status not found with id: " + statusId));
    }

    @Override
    public EvidenceStatus getEvidenceStatusByName(String statusName) {
        return evidenceStatusRepository.findByStatusName(statusName)
                .orElseThrow(() -> new EntityNotFoundException("Evidence status not found with name: " + statusName));
    }

    @Override
    public List<EvidenceStatus> getAllEvidenceStatuses() {
        return evidenceStatusRepository.findAll();
    }

    @Override
    public EvidenceStatus updateEvidenceStatus(Integer statusId, EvidenceStatus evidenceStatus) {
        EvidenceStatus existing = getEvidenceStatusById(statusId);
        existing.setStatusName(evidenceStatus.getStatusName());
        return evidenceStatusRepository.save(existing);
    }

    @Override
    public void deleteEvidenceStatus(Integer statusId) {
        EvidenceStatus existing = getEvidenceStatusById(statusId);
        evidenceStatusRepository.delete(existing);
    }
}
