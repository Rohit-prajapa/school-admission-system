package com.example.demo.repo;

import com.example.demo.domain.StaffRole;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StaffRoleRepository extends JpaRepository<StaffRole, Long> {
    List<StaffRole> findAllByInstitutionId(Long institutionId);
    Optional<StaffRole> findByIdAndInstitutionId(Long id, Long institutionId);
}
