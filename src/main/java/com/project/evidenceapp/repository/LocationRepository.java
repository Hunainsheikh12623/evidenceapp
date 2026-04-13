package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Integer> {
    List<Location> findByLocationNameContainingIgnoreCase(String keyword);
}
