package com.project.evidenceapp.repository;

import com.project.evidenceapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByBadgeNumber(String badgeNumber);
    boolean existsByBadgeNumber(String badgeNumber);
    boolean existsByUserId(Integer userId);
    List<User> findByRole_RoleName(String roleName);
}
