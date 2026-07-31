package com.springboot.hospital.repository;

import com.springboot.hospital.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    @Query("""
            select p
            from Patient p
            where p.id = ?1 AND p.isActive = true
            """)
    Optional<Patient> fetchById(long id);

    @Query("""
            select p
            from Patient p
            where p.isActive = true
            """)
    Page<Patient> fetchAll(Pageable pageable);

    @Query("""
            select p
            from Patient p
            where p.user.username = ?1
            """)
    Optional<Patient> getPatientByUsername(String patientUsername);
}
