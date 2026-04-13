package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.EvidenceAccessLog;
import com.project.evidenceapp.repository.EvidenceAccessLogRepository;
import com.project.evidenceapp.service.EvidenceAccessLogService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvidenceAccessLogServiceImpl implements EvidenceAccessLogService {

    private final EvidenceAccessLogRepository evidenceAccessLogRepository;

    @Override
    public EvidenceAccessLog createEvidenceAccessLog(EvidenceAccessLog accessLog) {
        return evidenceAccessLogRepository.save(accessLog);
    }

    @Override
    public EvidenceAccessLog getEvidenceAccessLogById(Integer logId) {
        return evidenceAccessLogRepository.findById(logId)
                .orElseThrow(() -> new EntityNotFoundException("Evidence access log not found with id: " + logId));
    }

    @Override
    public List<EvidenceAccessLog> getAllEvidenceAccessLogs() {
        return evidenceAccessLogRepository.findAll();
    }

    @Override
    public EvidenceAccessLog updateEvidenceAccessLog(Integer logId, EvidenceAccessLog accessLog) {
        EvidenceAccessLog existing = getEvidenceAccessLogById(logId);
        existing.setEvidence(accessLog.getEvidence());
        existing.setUser(accessLog.getUser());
        existing.setAccessTime(accessLog.getAccessTime());
        existing.setActionType(accessLog.getActionType());
        return evidenceAccessLogRepository.save(existing);
    }

    @Override
    public void deleteEvidenceAccessLog(Integer logId) {
        EvidenceAccessLog existing = getEvidenceAccessLogById(logId);
        evidenceAccessLogRepository.delete(existing);
    }

    @Override
    public List<EvidenceAccessLog> getAccessLogsByEvidenceId(Integer evidenceId) {
        return evidenceAccessLogRepository.findByEvidence_EvidenceIdOrderByAccessTimeDesc(evidenceId);
    }

    @Override
    public List<EvidenceAccessLog> getAccessLogsByUserId(Integer userId) {
        return evidenceAccessLogRepository.findByUser_UserIdOrderByAccessTimeDesc(userId);
    }

    @Override
    public List<EvidenceAccessLog> getAccessLogsByActionType(String actionType) {
        return evidenceAccessLogRepository.findByActionType(actionType);
    }
}
