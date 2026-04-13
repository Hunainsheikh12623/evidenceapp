package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.Evidence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EvidenceRepository extends JpaRepository<Evidence, Integer> {
    List<Evidence> findByCaseEntity_CaseId(Integer caseId);
    List<Evidence> findByStatus_StatusId(Integer statusId);
    List<Evidence> findByLocation_LocationId(Integer locationId);

    @Query("SELECT e FROM Evidence e WHERE e.description LIKE %:keyword%")
    List<Evidence> searchByDescription(@Param("keyword") String keyword);
}
