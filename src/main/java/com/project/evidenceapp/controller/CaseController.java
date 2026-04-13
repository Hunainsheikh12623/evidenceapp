package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.Case;
import com.project.evidenceapp.service.CaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseController {

    private final CaseService caseService;

    @PostMapping
    public ResponseEntity<Case> createCase(@RequestBody Case caseEntity) {
        return new ResponseEntity<>(caseService.createCase(caseEntity), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Case> getCaseById(@PathVariable Integer id) {
        return ResponseEntity.ok(caseService.getCaseById(id));
    }

    @GetMapping
    public ResponseEntity<List<Case>> getAllCases() {
        return ResponseEntity.ok(caseService.getAllCases());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Case> updateCase(@PathVariable Integer id, @RequestBody Case caseEntity) {
        return ResponseEntity.ok(caseService.updateCase(id, caseEntity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCase(@PathVariable Integer id) {
        caseService.deleteCase(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Case>> getCasesByStatus(@PathVariable String status) {
        return ResponseEntity.ok(caseService.getCasesByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Case>> searchCasesByTitle(@RequestParam String keyword) {
        return ResponseEntity.ok(caseService.searchCasesByTitle(keyword));
    }
}
