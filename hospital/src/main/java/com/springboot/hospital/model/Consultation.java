package com.springboot.hospital.model;

import com.springboot.hospital.enums.ConsultStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    @JoinColumn(name = "appointment_id", nullable = false, unique = true)
    private Appointment appointment;

    @Column(length = 2000)
    private String currentSymptoms;

    @Column(length = 2000)
    private String physicalExam;

    @Column(length = 2000)
    private String diagnosis;

    private String bloodPressure;
    private String pulseRate;
    private String temperature;

    private double height;
    private double weight;
    private double bmi;

    @Column(length = 2000)
    private String treatmentPlan;

    @Column(length = 1000)
    private String recommendedTest;

    @Column(length = 2000)
    private String doctorNotes;

    private LocalDate followUpDate;

    @Enumerated(EnumType.STRING)
    private ConsultStatus consultStatus = ConsultStatus.IN_PROGRESS;

    @CreationTimestamp
    private Instant consultDate;
}
