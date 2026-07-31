package com.springboot.hospital.repository;

import com.springboot.hospital.model.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    @Query("""
            select d
            from Doctor d
            where d.id = ?1 AND d.isActive = true
            """)
    Optional<Doctor> fetchById(long id);

    @Query("""
            select d
            from Doctor d
            where d.isActive = true
            """)
    Page<Doctor> fetchAll(Pageable pageable);

    List<Doctor> findByDepartmentId(long departmentId, Pageable pageable);

    @Query("""
            select d
            from Doctor d
            where d.user.username = ?1
            """)
    Optional<Doctor> getDoctorByUsername(String doctorUsername);
}
