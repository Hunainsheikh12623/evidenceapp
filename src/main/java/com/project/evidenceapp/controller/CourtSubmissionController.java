package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.CourtSubmission;
import com.project.evidenceapp.service.CourtSubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/court-submissions")
@RequiredArgsConstructor
public class CourtSubmissionController {

    private final CourtSubmissionService courtSubmissionService;

    @PostMapping
    public ResponseEntity<CourtSubmission> createCourtSubmission(@RequestBody CourtSubmission courtSubmission) {
        return new ResponseEntity<>(courtSubmissionService.createCourtSubmission(courtSubmission), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourtSubmission> getCourtSubmissionById(@PathVariable Integer id) {
        return ResponseEntity.ok(courtSubmissionService.getCourtSubmissionById(id));
    }

    @GetMapping
    public ResponseEntity<List<CourtSubmission>> getAllCourtSubmissions() {
        return ResponseEntity.ok(courtSubmissionService.getAllCourtSubmissions());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourtSubmission> updateCourtSubmission(@PathVariable Integer id,
            @RequestBody CourtSubmission courtSubmission) {
        return ResponseEntity.ok(courtSubmissionService.updateCourtSubmission(id, courtSubmission));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourtSubmission(@PathVariable Integer id) {
        courtSubmissionService.deleteCourtSubmission(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/evidence/{evidenceId}")
    public ResponseEntity<List<CourtSubmission>> getSubmissionsByEvidenceId(@PathVariable Integer evidenceId) {
        return ResponseEntity.ok(courtSubmissionService.getSubmissionsByEvidenceId(evidenceId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<CourtSubmission>> getSubmissionsByCourtName(@RequestParam String courtName) {
        return ResponseEntity.ok(courtSubmissionService.getSubmissionsByCourtName(courtName));
    }
}
