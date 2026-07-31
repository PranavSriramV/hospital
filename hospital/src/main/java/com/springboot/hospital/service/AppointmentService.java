package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.AppointmentReqDto;
import com.springboot.hospital.dto.response.AppointmentRespDto;
import com.springboot.hospital.enums.AppointmentStatus;
import com.springboot.hospital.enums.SlotStatus;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.AppointmentMapper;
import com.springboot.hospital.model.Appointment;
import com.springboot.hospital.model.Doctor;
import com.springboot.hospital.model.DoctorAvailability;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.repository.AppointmentRepository;
import com.springboot.hospital.repository.DoctorAvailabilityRepository;
import com.springboot.hospital.repository.DoctorRepository;
import com.springboot.hospital.repository.PatientRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final DoctorAvailabilityRepository doctorAvailabilityRepository;

    @Transactional
    public void book(String patientUsername, long doctorId, Long availabilityId, @Valid AppointmentReqDto dto) {
        // Step 1: Fetch Patient using patientUsername
        Patient patient = patientRepository.getPatientByUsername(patientUsername)
                .orElseThrow(() -> new ResourceNotFoundException("Patient username invalid"));

        // Step 2: Fetch Doctor using doctorId
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor id invalid"));

        // Step 3: Map dto to entity
        Appointment appointment = AppointmentMapper.convertDtoToEntity(dto);

        // Step 4: Attach patient and doctor to appointment
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        // Step 5: If availabilityId is given, fetch and attach it, mark slot as booked
        if (availabilityId != null) {
            DoctorAvailability availability = doctorAvailabilityRepository.findById(availabilityId)
                    .orElseThrow(() -> new ResourceNotFoundException("Availability id invalid"));

            availability.setSlotStatus(SlotStatus.BOOKED);
            doctorAvailabilityRepository.save(availability);

            appointment.setAvailability(availability);
        }

        // Step 6: Generate token number as count of existing appointments for the doctor on the same day + 1
        long existingCount = appointmentRepository
                .findByDoctorIdAndPreferredDate(doctorId, dto.preferredDate())
                .size();
        appointment.setTokenNumber((int) existingCount + 1);

        // Step 7: Save appointment in DB
        appointmentRepository.save(appointment);
    }

    public List<AppointmentRespDto> getByPatientUsername(String patientUsername, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "bookingDate"));
        List<Appointment> list = appointmentRepository.getByPatientUsername(patientUsername, pageable);

        return list
                .stream()
                .map(AppointmentMapper::convertEntityToDto)
                .toList();
    }

    public List<AppointmentRespDto> getByDoctorUsername(String doctorUsername, int page, int size) {
        Pageable pageable = PageRequest.of(page, size,Sort.by(Sort.Direction.DESC, "bookingDate"));
        List<Appointment> list = appointmentRepository.getByDoctorUsername(doctorUsername, pageable);

        return list
                .stream()
                .map(AppointmentMapper::convertEntityToDto)
                .toList();
    }

    public void cancel(long id, String cancellationReason) {
        // Validate this id, to check if it exists
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment id Invalid"));

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointment.setCancellationReason(cancellationReason);

        appointmentRepository.save(appointment);
    }

    public void confirm(long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment id Invalid"));

        appointment.setStatus(AppointmentStatus.CONFIRMED);

        appointmentRepository.save(appointment);
    }

    public void complete(long id, String remarks) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment id Invalid"));

        appointment.setStatus(AppointmentStatus.COMPLETED);
        appointment.setRemarks(remarks);

        appointmentRepository.save(appointment);
    }
}
