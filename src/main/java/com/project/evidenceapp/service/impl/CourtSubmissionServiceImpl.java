package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.CourtSubmission;
import com.project.evidenceapp.repository.CourtSubmissionRepository;
import com.project.evidenceapp.service.CourtSubmissionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourtSubmissionServiceImpl implements CourtSubmissionService {

    private final CourtSubmissionRepository courtSubmissionRepository;

    @Override
    public CourtSubmission createCourtSubmission(CourtSubmission courtSubmission) {
        return courtSubmissionRepository.save(courtSubmission);
    }

    @Override
    public CourtSubmission getCourtSubmissionById(Integer submissionId) {
        return courtSubmissionRepository.findById(submissionId)
                .orElseThrow(() -> new EntityNotFoundException("Court submission not found with id: " + submissionId));
    }

    @Override
    public List<CourtSubmission> getAllCourtSubmissions() {
        return courtSubmissionRepository.findAll();
    }

    @Override
    public CourtSubmission updateCourtSubmission(Integer submissionId, CourtSubmission courtSubmission) {
        CourtSubmission existing = getCourtSubmissionById(submissionId);
        existing.setEvidence(courtSubmission.getEvidence());
        existing.setCourtName(courtSubmission.getCourtName());
        existing.setSubmissionDate(courtSubmission.getSubmissionDate());
        return courtSubmissionRepository.save(existing);
    }

    @Override
    public void deleteCourtSubmission(Integer submissionId) {
        CourtSubmission existing = getCourtSubmissionById(submissionId);
        courtSubmissionRepository.delete(existing);
    }

    @Override
    public List<CourtSubmission> getSubmissionsByEvidenceId(Integer evidenceId) {
        return courtSubmissionRepository.findByEvidence_EvidenceId(evidenceId);
    }

    @Override
    public List<CourtSubmission> getSubmissionsByCourtName(String courtName) {
        return courtSubmissionRepository.findByCourtNameContainingIgnoreCase(courtName);
    }
}
