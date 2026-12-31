package com.example.demo.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "staff_roles")
public class StaffRole {
    @Id
    private Long id;

    @Column(name = "institution_id", nullable = false)
    private Long institutionId;

    @Column(name = "staff_email", nullable = false)
    private String staffEmail;

    @Column(name = "role_code", nullable = false)
    private String roleCode;

    protected StaffRole() {}

    public StaffRole(Long id, Long institutionId, String staffEmail, String roleCode) {
        this.id = id;
        this.institutionId = institutionId;
        this.staffEmail = staffEmail;
        this.roleCode = roleCode;
    }

    public Long getId() { return id; }
    public Long getInstitutionId() { return institutionId; }
    public String getStaffEmail() { return staffEmail; }
    public String getRoleCode() { return roleCode; }
}
