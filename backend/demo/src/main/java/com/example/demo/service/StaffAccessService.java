package com.example.demo.service;

import com.example.demo.api.ResourceNotFoundException;
import com.example.demo.api.TenantContext;
import com.example.demo.domain.StaffRole;
import com.example.demo.repo.StaffRoleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StaffAccessService {
    private final StaffRoleRepository staffRoleRepository;

    public StaffAccessService(StaffRoleRepository staffRoleRepository) {
        this.staffRoleRepository = staffRoleRepository;
    }

    private Long requireTenantId() {
        Long tenantId = TenantContext.getInstitutionId();
        if (tenantId == null) {
            throw new IllegalStateException("Missing X-Institution-Id tenant context");
        }
        return tenantId;
    }

    public List<StaffRole> listStaffForCurrentTenant() {
        return staffRoleRepository.findAllByInstitutionId(requireTenantId());
    }

    public StaffRole getStaffRoleForCurrentTenant(Long id) {
        return staffRoleRepository.findByIdAndInstitutionId(id, requireTenantId())
                .orElseThrow(() -> new ResourceNotFoundException("Staff role not found"));
    }
}
