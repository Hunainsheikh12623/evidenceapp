package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.EvidenceAccessLog;
import com.project.evidenceapp.service.EvidenceAccessLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evidence-access-logs")
@RequiredArgsConstructor
public class EvidenceAccessLogController {

    private final EvidenceAccessLogService evidenceAccessLogService;

    @PostMapping
    public ResponseEntity<EvidenceAccessLog> createEvidenceAccessLog(@RequestBody EvidenceAccessLog accessLog) {
        return new ResponseEntity<>(evidenceAccessLogService.createEvidenceAccessLog(accessLog), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvidenceAccessLog> getEvidenceAccessLogById(@PathVariable Integer id) {
        return ResponseEntity.ok(evidenceAccessLogService.getEvidenceAccessLogById(id));
    }

    @GetMapping
    public ResponseEntity<List<EvidenceAccessLog>> getAllEvidenceAccessLogs() {
        return ResponseEntity.ok(evidenceAccessLogService.getAllEvidenceAccessLogs());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvidenceAccessLog> updateEvidenceAccessLog(@PathVariable Integer id,
            @RequestBody EvidenceAccessLog accessLog) {
        return ResponseEntity.ok(evidenceAccessLogService.updateEvidenceAccessLog(id, accessLog));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvidenceAccessLog(@PathVariable Integer id) {
        evidenceAccessLogService.deleteEvidenceAccessLog(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/evidence/{evidenceId}")
    public ResponseEntity<List<EvidenceAccessLog>> getAccessLogsByEvidenceId(@PathVariable Integer evidenceId) {
        return ResponseEntity.ok(evidenceAccessLogService.getAccessLogsByEvidenceId(evidenceId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EvidenceAccessLog>> getAccessLogsByUserId(@PathVariable Integer userId) {
        return ResponseEntity.ok(evidenceAccessLogService.getAccessLogsByUserId(userId));
    }

    @GetMapping("/action/{actionType}")
    public ResponseEntity<List<EvidenceAccessLog>> getAccessLogsByActionType(@PathVariable String actionType) {
        return ResponseEntity.ok(evidenceAccessLogService.getAccessLogsByActionType(actionType));
    }
}
