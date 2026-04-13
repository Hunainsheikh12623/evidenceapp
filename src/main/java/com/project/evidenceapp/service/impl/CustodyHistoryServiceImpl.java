package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.CustodyHistory;
import com.project.evidenceapp.repository.CustodyHistoryRepository;
import com.project.evidenceapp.service.CustodyHistoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustodyHistoryServiceImpl implements CustodyHistoryService {

    private final CustodyHistoryRepository custodyHistoryRepository;

    @Override
    public CustodyHistory createCustodyHistory(CustodyHistory custodyHistory) {
        return custodyHistoryRepository.save(custodyHistory);
    }

    @Override
    public CustodyHistory getCustodyHistoryById(Integer custodyId) {
        return custodyHistoryRepository.findById(custodyId)
                .orElseThrow(() -> new EntityNotFoundException("Custody history not found with id: " + custodyId));
    }

    @Override
    public List<CustodyHistory> getAllCustodyHistory() {
        return custodyHistoryRepository.findAll();
    }

    @Override
    public CustodyHistory updateCustodyHistory(Integer custodyId, CustodyHistory custodyHistory) {
        CustodyHistory existing = getCustodyHistoryById(custodyId);
        existing.setEvidence(custodyHistory.getEvidence());
        existing.setOfficer(custodyHistory.getOfficer());
        existing.setTransferDate(custodyHistory.getTransferDate());
        existing.setRemarks(custodyHistory.getRemarks());
        return custodyHistoryRepository.save(existing);
    }

    @Override
    public void deleteCustodyHistory(Integer custodyId) {
        CustodyHistory existing = getCustodyHistoryById(custodyId);
        custodyHistoryRepository.delete(existing);
    }

    @Override
    public List<CustodyHistory> getCustodyHistoryByEvidenceId(Integer evidenceId) {
        return custodyHistoryRepository.findByEvidence_EvidenceIdOrderByTransferDateDesc(evidenceId);
    }

    @Override
    public List<CustodyHistory> getCustodyHistoryByOfficerId(Integer officerId) {
        return custodyHistoryRepository.findByOfficer_UserId(officerId);
    }
}
