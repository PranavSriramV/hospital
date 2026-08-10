package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.PatientDto;
import com.springboot.hospital.dto.response.PatientRespDto;
import com.springboot.hospital.enums.Gender;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.PatientMapper;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.model.User;
import com.springboot.hospital.repository.PatientRepository;
import com.springboot.hospital.repository.UserRepository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PatientServiceTest {

    @InjectMocks
    private PatientService patientService;

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private Patient patient1;
    private User user1;

    private Patient patient2;
    private User user2;

    private Patient patient3;
    private User user3;


    @BeforeEach
    public void init() {


        patient1 = new Patient(
                1L,
                "John Doe",
                LocalDate.of(2000, 1, 10),
                Gender.MALE,
                "9876543210",
                "john@gmail.com",
                "O+",
                175,
                70,
                "Chennai",
                "9876500000",
                "None",
                "No medical history",
                "HDFC",
                "INS001",
                true,
                null,
                user1
        );



        patient2 = new Patient(
                2L,
                "Jane Doe",
                LocalDate.of(1999, 5, 20),
                Gender.FEMALE,
                "9876543211",
                "jane@gmail.com",
                "A+",
                165,
                60,
                "Bangalore",
                "9876500001",
                "Dust Allergy",
                "No medical history",
                "LIC",
                "INS002",
                true,
                null,
                user2
        );


        patient3 = new Patient(
                3L,
                "Jack Doe",
                LocalDate.of(2001, 8, 15),
                Gender.MALE,
                "9876543212",
                "jack@gmail.com",
                "B+",
                180,
                75,
                "Coimbatore",
                "9876500002",
                "None",
                "Asthma",
                "Star Health",
                "INS003",
                true,
                null,
                user3
        );
    }


    @Test
    public void getByIdTestPresent() {

        /*
        When patientRepository.fetchById(5) gets called,
        it will return patient1 instead of going to DB.
        */
        when(patientRepository.fetchById(5L))
                .thenReturn(Optional.of(patient1));

        PatientRespDto patientRespDto =
                PatientMapper.mapEntityToDto(patient1);

        /*
        Actual call:
        patientService.getById(5)
        */
        Assertions.assertEquals(
                patientRespDto,
                patientService.getById(5L)
        );

        /*
        Repository method must be called only once.
        */
        verify(patientRepository, times(1))
                .fetchById(5L);
    }


    @Test
    public void getByIdTestNotPresent() {

        when(patientRepository.fetchById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Patient id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> patientService.getById(10L)
                ).getMessage()
        );

        verify(patientRepository, times(1))
                .fetchById(10L);
    }


    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 = PageRequest.of(
                page,
                size,
                Sort.by(
                        Sort.Direction.DESC,
                        "registrationDate"
                )
        );

        Page<Patient> pagePatient =
                new PageImpl<>(
                        List.of(patient1, patient2)
                );

        when(patientRepository.fetchAll(pageable1))
                .thenReturn(pagePatient);


        size = 3;

        Pageable pageable2 = PageRequest.of(
                page,
                size,
                Sort.by(
                        Sort.Direction.DESC,
                        "registrationDate"
                )
        );

        pagePatient =
                new PageImpl<>(
                        List.of(patient1, patient2, patient3)
                );

        when(patientRepository.fetchAll(pageable2))
                .thenReturn(pagePatient);


        Assertions.assertEquals(
                2,
                patientService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                patientService.getAll(0, 3).size()
        );


        Assertions.assertThrows(
                RuntimeException.class,
                () -> patientService.getAll(0, 0)
        );


        verify(patientRepository, times(1))
                .fetchAll(pageable1);

        verify(patientRepository, times(1))
                .fetchAll(pageable2);
    }


    @Test
    public void updateTest() {

        when(patientRepository.fetchById(10L))
                .thenReturn(Optional.of(patient1));

        PatientDto patientDto = new PatientDto(
                "John J. Doe",
                LocalDate.of(2000, 1, 10),
                Gender.MALE,
                "9999999999",
                "johnnew@gmail.com",
                "O+",
                180,
                75,
                "London",
                "8888888888",
                "Dust Allergy",
                "Asthma",
                "HDFC",
                "INS999",
                "john",
                "john@123"
        );

        /*
        Actual call.
        */
        patientService.update(10L, patientDto);


        verify(patientRepository, times(1))
                .fetchById(10L);

        verify(patientRepository, times(1))
                .save(patient1);


        /*
        Check whether DTO values were copied
        into the existing patient.
        */
        Assertions.assertEquals(
                patientDto.fullName(),
                patient1.getFullName()
        );

        Assertions.assertEquals(
                patientDto.mobileNumber(),
                patient1.getMobileNumber()
        );

        Assertions.assertEquals(
                patientDto.address(),
                patient1.getAddress()
        );

        Assertions.assertEquals(
                patientDto.allergies(),
                patient1.getAllergies()
        );

        Assertions.assertEquals(
                patientDto.medicalHistory(),
                patient1.getMedicalHistory()
        );

        Assertions.assertEquals(
                patientDto.insuranceProvider(),
                patient1.getInsuranceProvider()
        );

        Assertions.assertEquals(
                patientDto.insuranceNumber(),
                patient1.getInsuranceNumber()
        );
    }


    @Test
    public void updateTestForInvalidPatientId() {

        when(patientRepository.fetchById(11L))
                .thenReturn(Optional.empty());

        PatientDto patientDto = new PatientDto(
                "John J. Doe",
                LocalDate.of(2000, 1, 10),
                Gender.MALE,
                "9999999999",
                "john@gmail.com",
                "O+",
                180,
                75,
                "London",
                "8888888888",
                "None",
                "None",
                "HDFC",
                "INS999",
                "john",
                "john@123"
        );


        Assertions.assertEquals(
                "Patient id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> patientService.update(11L, patientDto)
                ).getMessage()
        );


        verify(patientRepository, times(1))
                .fetchById(11L);

        verify(patientRepository, never())
                .save(any(Patient.class));
    }



    @Test
    public void deleteTest() {

        /*
        Prepare patient.
        */
        when(patientRepository.fetchById(10L))
                .thenReturn(Optional.of(patient1));


        /*
        Actual call.
        */
        patientService.delete(10L);


        /*
        Soft delete changes isActive to false.
        */
        Assertions.assertFalse(
                patient1.isActive()
        );


        /*
        Verify repository calls.
        */
        verify(patientRepository, times(1))
                .fetchById(10L);

        verify(patientRepository, times(1))
                .save(patient1);
    }


    @Test
    public void deleteTestNotFound() {

        /*
        No patient exists with id 11.
        */
        when(patientRepository.fetchById(11L))
                .thenReturn(Optional.empty());


        Assertions.assertEquals(
                "Patient id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> patientService.delete(11L)
                ).getMessage()
        );


        /*
        fetchById is called once,
        but save should never be called.
        */
        verify(patientRepository, times(1))
                .fetchById(11L);

        verify(patientRepository, never())
                .save(any(Patient.class));
    }
}