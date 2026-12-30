package com.example.demo;

import com.example.demo.controller.AdmissionApplicationController;
import com.example.demo.entity.AdmissionApplication;
import com.example.demo.repository.AdmissionApplicationRepository;
import com.example.demo.service.EligibilityService;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class AdmissionApplicationControllerTest {

    @Test
    void testDuplicateApplication() {

        AdmissionApplicationRepository repository =
                mock(AdmissionApplicationRepository.class);

        EligibilityService eligibilityService =
                mock(EligibilityService.class);

        AdmissionApplicationController controller =
                new AdmissionApplicationController(
                        repository, eligibilityService);

        AdmissionApplication application =
                new AdmissionApplication();

        application.setFormNo("TEST001");

        when(repository.existsByFormNo("TEST001"))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.createApplication(application)
        );

        assertEquals(409, exception.getStatusCode().value());
        assertEquals(
                "Duplicate application: Form number already exists",
                exception.getReason()
        );
        verify(repository, never())
                .save(any(AdmissionApplication.class));
    }
}
