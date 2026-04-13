package com.project.evidenceapp.controller;

import com.project.evidenceapp.entity.CustodyHistory;
import com.project.evidenceapp.service.CustodyHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/custody-history")
@RequiredArgsConstructor
public class CustodyHistoryController {

    private final CustodyHistoryService custodyHistoryService;

    @PostMapping
    public ResponseEntity<CustodyHistory> createCustodyHistory(@RequestBody CustodyHistory custodyHistory) {
        return new ResponseEntity<>(custodyHistoryService.createCustodyHistory(custodyHistory), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustodyHistory> getCustodyHistoryById(@PathVariable Integer id) {
        return ResponseEntity.ok(custodyHistoryService.getCustodyHistoryById(id));
    }

    @GetMapping
    public ResponseEntity<List<CustodyHistory>> getAllCustodyHistory() {
        return ResponseEntity.ok(custodyHistoryService.getAllCustodyHistory());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustodyHistory> updateCustodyHistory(@PathVariable Integer id,
            @RequestBody CustodyHistory custodyHistory) {
        return ResponseEntity.ok(custodyHistoryService.updateCustodyHistory(id, custodyHistory));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustodyHistory(@PathVariable Integer id) {
        custodyHistoryService.deleteCustodyHistory(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/evidence/{evidenceId}")
    public ResponseEntity<List<CustodyHistory>> getCustodyHistoryByEvidenceId(@PathVariable Integer evidenceId) {
        return ResponseEntity.ok(custodyHistoryService.getCustodyHistoryByEvidenceId(evidenceId));
    }

    @GetMapping("/officer/{officerId}")
    public ResponseEntity<List<CustodyHistory>> getCustodyHistoryByOfficerId(@PathVariable Integer officerId) {
        return ResponseEntity.ok(custodyHistoryService.getCustodyHistoryByOfficerId(officerId));
    }
}
