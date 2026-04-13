package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.EvidenceAccessLog;
import java.util.List;

public interface EvidenceAccessLogService {
    EvidenceAccessLog createEvidenceAccessLog(EvidenceAccessLog accessLog);

    EvidenceAccessLog getEvidenceAccessLogById(Integer logId);

    List<EvidenceAccessLog> getAllEvidenceAccessLogs();

    EvidenceAccessLog updateEvidenceAccessLog(Integer logId, EvidenceAccessLog accessLog);

    void deleteEvidenceAccessLog(Integer logId);

    List<EvidenceAccessLog> getAccessLogsByEvidenceId(Integer evidenceId);

    List<EvidenceAccessLog> getAccessLogsByUserId(Integer userId);

    List<EvidenceAccessLog> getAccessLogsByActionType(String actionType);
}
