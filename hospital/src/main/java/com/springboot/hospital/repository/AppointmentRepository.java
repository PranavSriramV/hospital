package com.springboot.hospital.repository;

import com.springboot.hospital.dto.response.DoctorStatDto;
import com.springboot.hospital.model.Appointment;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @Query("""
            select a
            from Appointment a
            where a.patient.user.username = ?1
            order by a.bookingDate DESC
            """)
    List<Appointment> getByPatientUsername(String patientUsername, Pageable pageable);

    @Query("""
            select a
            from Appointment a
            where a.doctor.user.username = ?1
            order by a.preferredDate ASC
            """)
    List<Appointment> getByDoctorUsername(String doctorUsername, Pageable pageable);

    @Query("""
             select d.name as doctorName, count(*) as numberOfAppointments
             from Appointment a JOIN a.doctor d
             group by d.name
             """)
    List<DoctorStatDto> getAppointmentCountForEachDoctor();

    List<Appointment> findByDoctorIdAndPreferredDate(long doctorId, java.time.LocalDate preferredDate);
}
