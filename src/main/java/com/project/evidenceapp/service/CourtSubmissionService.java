package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.CourtSubmission;
import java.util.List;

public interface CourtSubmissionService {
    CourtSubmission createCourtSubmission(CourtSubmission courtSubmission);

    CourtSubmission getCourtSubmissionById(Integer submissionId);

    List<CourtSubmission> getAllCourtSubmissions();

    CourtSubmission updateCourtSubmission(Integer submissionId, CourtSubmission courtSubmission);

    void deleteCourtSubmission(Integer submissionId);

    List<CourtSubmission> getSubmissionsByEvidenceId(Integer evidenceId);

    List<CourtSubmission> getSubmissionsByCourtName(String courtName);
}
