package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.CaseAssignment;
import com.project.evidenceapp.repository.CaseAssignmentRepository;
import com.project.evidenceapp.service.CaseAssignmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CaseAssignmentServiceImpl implements CaseAssignmentService {

    private final CaseAssignmentRepository caseAssignmentRepository;

    @Override
    public CaseAssignment createCaseAssignment(CaseAssignment caseAssignment) {
        return caseAssignmentRepository.save(caseAssignment);
    }

    @Override
    public CaseAssignment getCaseAssignmentById(Integer assignmentId) {
        return caseAssignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new EntityNotFoundException("Case assignment not found with id: " + assignmentId));
    }

    @Override
    public List<CaseAssignment> getAllCaseAssignments() {
        return caseAssignmentRepository.findAll();
    }

    @Override
    public CaseAssignment updateCaseAssignment(Integer assignmentId, CaseAssignment caseAssignment) {
        CaseAssignment existingAssignment = getCaseAssignmentById(assignmentId);
        existingAssignment.setCaseEntity(caseAssignment.getCaseEntity());
        existingAssignment.setOfficer(caseAssignment.getOfficer());
        existingAssignment.setAssignedDate(caseAssignment.getAssignedDate());
        existingAssignment.setStatus(caseAssignment.getStatus());
        return caseAssignmentRepository.save(existingAssignment);
    }

    @Override
    public void deleteCaseAssignment(Integer assignmentId) {
        CaseAssignment existingAssignment = getCaseAssignmentById(assignmentId);
        caseAssignmentRepository.delete(existingAssignment);
    }

    @Override
    public List<CaseAssignment> getAssignmentsByCaseId(Integer caseId) {
        return caseAssignmentRepository.findByCaseEntity_CaseId(caseId);
    }

    @Override
    public List<CaseAssignment> getAssignmentsByOfficerId(Integer officerId) {
        return caseAssignmentRepository.findByOfficer_UserId(officerId);
    }
}
