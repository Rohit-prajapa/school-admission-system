package com.example.demo;

import com.example.demo.entity.AdmissionApplication;
import com.example.demo.repository.AdmissionApplicationRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class AdmissionApplicationDatabaseTest {

    @Autowired
    private AdmissionApplicationRepository repository;

    @Test
    void shouldRejectDuplicateFormNumber() {

        AdmissionApplication first = new AdmissionApplication();
        first.setFormNo("DBTEST001");

        repository.saveAndFlush(first);

        AdmissionApplication second = new AdmissionApplication();
        second.setFormNo("DBTEST001");

        assertThrows(
                DataIntegrityViolationException.class,
                () -> repository.saveAndFlush(second)
        );
    }
}
