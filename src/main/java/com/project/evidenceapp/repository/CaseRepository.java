package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.Case;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CaseRepository extends JpaRepository<Case, Integer> {
    List<Case> findByStatus(String status);
    List<Case> findByCaseTitleContainingIgnoreCase(String keyword);
}
