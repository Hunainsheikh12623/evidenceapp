package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.Case;
import java.util.List;

public interface CaseService {
    Case createCase(Case caseEntity);

    Case getCaseById(Integer caseId);

    List<Case> getAllCases();

    Case updateCase(Integer caseId, Case caseEntity);

    void deleteCase(Integer caseId);

    List<Case> getCasesByStatus(String status);

    List<Case> searchCasesByTitle(String keyword);
}
