package com.springboot.hospital.model;

import com.springboot.hospital.enums.Gender;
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
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String fullName;

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String mobileNumber;
    private String email;
    private String bloodGroup;
    private double height;
    private double weight;

    @Column(length = 1000)
    private String address;

    private String emergencyContact;

    @Column(length = 2000)
    private String allergies;

    @Column(length = 2000)
    private String medicalHistory;

    private String insuranceProvider;
    private String insuranceNumber;

    private boolean isActive = true;

    @CreationTimestamp
    private Instant registrationDate;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
