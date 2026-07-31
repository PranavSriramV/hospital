package com.springboot.hospital.repository;

import com.springboot.hospital.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    @Query("""
            select c
            from Consultation c
            where c.appointment.id = ?1
            """)
    Optional<Consultation> getByAppointmentId(long appointmentId);
}
