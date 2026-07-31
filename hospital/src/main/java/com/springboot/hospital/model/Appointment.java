package com.springboot.hospital.model;

import com.springboot.hospital.enums.AppointmentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "availability_id")
    private DoctorAvailability availability;

    @CreationTimestamp
    private Instant bookingDate;

    private LocalDate preferredDate;
    private LocalTime preferredTime;

    private String appointmentType;
    private String natureOfVisit;

    @Column(length = 2000)
    private String symptomsDescription;

    private int tokenNumber;
    private String roomNumber;
    private String meetingLink;

    @Column(length = 1000)
    private String cancellationReason;

    @Column(length = 1000)
    private String remarks;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status = AppointmentStatus.PENDING;
}
