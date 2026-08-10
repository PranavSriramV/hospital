package com.springboot.hospital.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String specialty;
    private String qualification;
    private String experience;
    private String designation;

    @Column(nullable = false, unique = true)
    private String licenseNumber;

    private double consultationFee;
    private String hospitalName;

    // Comma separated days, e.g. "MON,TUE,WED"
    private String availableDays;
    private LocalTime availableFrom;
    private LocalTime availableTo;

    private String email;
    private String mobileNumber;
    private String profileImage;

    private boolean isActive = true;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    private String imageUrl;
}
