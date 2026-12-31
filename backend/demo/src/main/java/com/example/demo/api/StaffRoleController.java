package com.example.demo.api;

import com.example.demo.domain.StaffRole;
import com.example.demo.service.StaffAccessService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/staff-roles")
public class StaffRoleController {
    private final StaffAccessService staffAccessService;

    public StaffRoleController(StaffAccessService staffAccessService) {
        this.staffAccessService = staffAccessService;
    }

    @GetMapping
    public List<StaffRole> list() { return staffAccessService.listStaffForCurrentTenant(); }

    @GetMapping("/{id}")
    public StaffRole getById(@PathVariable Long id) { return staffAccessService.getStaffRoleForCurrentTenant(id); }
}
