package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.CaseAssignment;
import com.project.evidenceapp.service.CaseAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/case-assignments")
@RequiredArgsConstructor
public class CaseAssignmentController {

    private final CaseAssignmentService caseAssignmentService;

    @PostMapping
    public ResponseEntity<CaseAssignment> createCaseAssignment(@RequestBody CaseAssignment caseAssignment) {
        return new ResponseEntity<>(caseAssignmentService.createCaseAssignment(caseAssignment), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CaseAssignment> getCaseAssignmentById(@PathVariable Integer id) {
        return ResponseEntity.ok(caseAssignmentService.getCaseAssignmentById(id));
    }

    @GetMapping
    public ResponseEntity<List<CaseAssignment>> getAllCaseAssignments() {
        return ResponseEntity.ok(caseAssignmentService.getAllCaseAssignments());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CaseAssignment> updateCaseAssignment(@PathVariable Integer id,
            @RequestBody CaseAssignment caseAssignment) {
        return ResponseEntity.ok(caseAssignmentService.updateCaseAssignment(id, caseAssignment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCaseAssignment(@PathVariable Integer id) {
        caseAssignmentService.deleteCaseAssignment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<List<CaseAssignment>> getAssignmentsByCaseId(@PathVariable Integer caseId) {
        return ResponseEntity.ok(caseAssignmentService.getAssignmentsByCaseId(caseId));
    }

    @GetMapping("/officer/{officerId}")
    public ResponseEntity<List<CaseAssignment>> getAssignmentsByOfficerId(@PathVariable Integer officerId) {
        return ResponseEntity.ok(caseAssignmentService.getAssignmentsByOfficerId(officerId));
    }
}
