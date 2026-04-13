package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.EvidenceStatus;
import com.project.evidenceapp.service.EvidenceStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evidence-status")
@RequiredArgsConstructor
public class EvidenceStatusController {

    private final EvidenceStatusService evidenceStatusService;

    @PostMapping
    public ResponseEntity<EvidenceStatus> createEvidenceStatus(@RequestBody EvidenceStatus evidenceStatus) {
        return new ResponseEntity<>(evidenceStatusService.createEvidenceStatus(evidenceStatus), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvidenceStatus> getEvidenceStatusById(@PathVariable Integer id) {
        return ResponseEntity.ok(evidenceStatusService.getEvidenceStatusById(id));
    }

    @GetMapping
    public ResponseEntity<List<EvidenceStatus>> getAllEvidenceStatuses() {
        return ResponseEntity.ok(evidenceStatusService.getAllEvidenceStatuses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvidenceStatus> updateEvidenceStatus(@PathVariable Integer id,
            @RequestBody EvidenceStatus evidenceStatus) {
        return ResponseEntity.ok(evidenceStatusService.updateEvidenceStatus(id, evidenceStatus));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvidenceStatus(@PathVariable Integer id) {
        evidenceStatusService.deleteEvidenceStatus(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/name/{statusName}")
    public ResponseEntity<EvidenceStatus> getEvidenceStatusByName(@PathVariable String statusName) {
        return ResponseEntity.ok(evidenceStatusService.getEvidenceStatusByName(statusName));
    }
}
