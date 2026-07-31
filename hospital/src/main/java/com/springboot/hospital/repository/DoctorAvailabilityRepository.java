package com.springboot.hospital.repository;

import com.springboot.hospital.enums.SlotStatus;
import com.springboot.hospital.model.DoctorAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DoctorAvailabilityRepository extends JpaRepository<DoctorAvailability, Long> {
    @Query("""
            select a
            from DoctorAvailability a
            where a.doctor.id = ?1 AND a.slotStatus = ?2
            """)
    List<DoctorAvailability> getByDoctorIdAndStatus(long doctorId, SlotStatus slotStatus);
}
