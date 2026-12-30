package com.example.demo.controller;

import com.example.demo.entity.AdmissionApplication;
import com.example.demo.repository.AdmissionApplicationRepository;
import com.example.demo.service.EligibilityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/admissions")
@CrossOrigin(origins = "*")
public class AdmissionApplicationController {
    private final EligibilityService eligibilityService;

    private final AdmissionApplicationRepository repository;

    public AdmissionApplicationController(
            AdmissionApplicationRepository repository,
            EligibilityService eligibilityService) {

        this.repository = repository;
        this.eligibilityService = eligibilityService;
    }

    @GetMapping
    public List<AdmissionApplication> getAllApplications() {
        return repository.findAll();
    }

    @PostMapping
    public AdmissionApplication createApplication(
            @RequestBody AdmissionApplication application) {

        if (repository.existsByFormNo(application.getFormNo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Duplicate application: Form number already exists"
            );
        }

        return repository.save(application);
    }

    @GetMapping("/{id}")
    public AdmissionApplication getApplicationById(
            @PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));
    }
    @GetMapping("/{id}/eligibility")
    public String checkEligibility(@PathVariable Long id) {

        AdmissionApplication application = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        boolean eligible = eligibilityService.isEligible(application);

        if (eligible) {
            return "Student is eligible for " +
                    application.getStreamPreference();
        } else {
            return "Student is not eligible for " +
                    application.getStreamPreference();
        }
    }
}
