package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.Evidence;
import com.project.evidenceapp.service.EvidenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evidence")
@RequiredArgsConstructor
public class EvidenceController {

    private final EvidenceService evidenceService;

    @PostMapping
    public ResponseEntity<Evidence> createEvidence(@RequestBody Evidence evidence) {
        return new ResponseEntity<>(evidenceService.createEvidence(evidence), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evidence> getEvidenceById(@PathVariable Integer id) {
        return ResponseEntity.ok(evidenceService.getEvidenceById(id));
    }

    @GetMapping
    public ResponseEntity<List<Evidence>> getAllEvidence() {
        return ResponseEntity.ok(evidenceService.getAllEvidence());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Evidence> updateEvidence(@PathVariable Integer id, @RequestBody Evidence evidence) {
        return ResponseEntity.ok(evidenceService.updateEvidence(id, evidence));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvidence(@PathVariable Integer id) {
        evidenceService.deleteEvidence(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<List<Evidence>> getEvidenceByCaseId(@PathVariable Integer caseId) {
        return ResponseEntity.ok(evidenceService.getEvidenceByCaseId(caseId));
    }

    @GetMapping("/status/{statusId}")
    public ResponseEntity<List<Evidence>> getEvidenceByStatusId(@PathVariable Integer statusId) {
        return ResponseEntity.ok(evidenceService.getEvidenceByStatusId(statusId));
    }

    @GetMapping("/location/{locationId}")
    public ResponseEntity<List<Evidence>> getEvidenceByLocationId(@PathVariable Integer locationId) {
        return ResponseEntity.ok(evidenceService.getEvidenceByLocationId(locationId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Evidence>> searchEvidenceByDescription(@RequestParam String keyword) {
        return ResponseEntity.ok(evidenceService.searchEvidenceByDescription(keyword));
    }
}
