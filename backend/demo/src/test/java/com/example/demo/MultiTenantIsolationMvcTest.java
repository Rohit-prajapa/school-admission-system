package com.example.demo;

import com.example.demo.api.ApiExceptionHandler;
import com.example.demo.api.StaffRoleController;
import com.example.demo.api.TenantHeaderFilter;
import com.example.demo.domain.StaffRole;
import com.example.demo.repo.StaffRoleRepository;
import com.example.demo.service.StaffAccessService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StaffRoleController.class)
@Import({StaffAccessService.class, TenantHeaderFilter.class, ApiExceptionHandler.class})
class MultiTenantIsolationMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StaffRoleRepository staffRoleRepository;

    @Test
    void crossTenantIdReturns404() throws Exception {
        when(staffRoleRepository.findByIdAndInstitutionId(20L, 1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/staff-roles/20").header("X-Institution-Id", "1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void listReturnsOnlyCurrentInstitutionRecords() throws Exception {
        when(staffRoleRepository.findAllByInstitutionId(1L))
                .thenReturn(List.of(new StaffRole(10L, 1L, "staff1@kps.edu", "ADMISSIONS")));

        mockMvc.perform(get("/api/staff-roles").header("X-Institution-Id", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].institutionId").value(1));
    }
}
