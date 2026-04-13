package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.CaseAssignment;
import java.util.List;

public interface CaseAssignmentService {
    CaseAssignment createCaseAssignment(CaseAssignment caseAssignment);
    CaseAssignment getCaseAssignmentById(Integer assignmentId);
    List<CaseAssignment> getAllCaseAssignments();
    CaseAssignment updateCaseAssignment(Integer assignmentId, CaseAssignment caseAssignment);
    void deleteCaseAssignment(Integer assignmentId);
    List<CaseAssignment> getAssignmentsByCaseId(Integer caseId);
    List<CaseAssignment> getAssignmentsByOfficerId(Integer officerId);
}
