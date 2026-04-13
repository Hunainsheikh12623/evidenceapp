package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.Case;
import com.project.evidenceapp.repository.CaseRepository;
import com.project.evidenceapp.service.CaseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CaseServiceImpl implements CaseService {

    private final CaseRepository caseRepository;

    @Override
    public Case createCase(Case caseEntity) {
        return caseRepository.save(caseEntity);
    }

    @Override
    public Case getCaseById(Integer caseId) {
        return caseRepository.findById(caseId)
                .orElseThrow(() -> new EntityNotFoundException("Case not found with id: " + caseId));
    }

    @Override
    public List<Case> getAllCases() {
        return caseRepository.findAll();
    }

    @Override
    public Case updateCase(Integer caseId, Case caseEntity) {
        Case existingCase = getCaseById(caseId);
        existingCase.setCaseTitle(caseEntity.getCaseTitle());
        existingCase.setCaseDescription(caseEntity.getCaseDescription());
        existingCase.setDateOpened(caseEntity.getDateOpened());
        existingCase.setStatus(caseEntity.getStatus());
        return caseRepository.save(existingCase);
    }

    @Override
    public void deleteCase(Integer caseId) {
        Case existingCase = getCaseById(caseId);
        caseRepository.delete(existingCase);
    }

    @Override
    public List<Case> getCasesByStatus(String status) {
        return caseRepository.findByStatus(status);
    }

    @Override
    public List<Case> searchCasesByTitle(String keyword) {
        return caseRepository.findByCaseTitleContainingIgnoreCase(keyword);
    }
}
