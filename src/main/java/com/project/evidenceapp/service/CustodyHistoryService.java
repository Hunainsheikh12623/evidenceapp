package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.CustodyHistory;
import java.util.List;

public interface CustodyHistoryService {
    CustodyHistory createCustodyHistory(CustodyHistory custodyHistory);

    CustodyHistory getCustodyHistoryById(Integer custodyId);

    List<CustodyHistory> getAllCustodyHistory();

    CustodyHistory updateCustodyHistory(Integer custodyId, CustodyHistory custodyHistory);

    void deleteCustodyHistory(Integer custodyId);

    List<CustodyHistory> getCustodyHistoryByEvidenceId(Integer evidenceId);

    List<CustodyHistory> getCustodyHistoryByOfficerId(Integer officerId);
}
