package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.PaymentReqDto;
import com.springboot.hospital.dto.response.PaymentRespDto;
import com.springboot.hospital.enums.PaymentStatus;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.PaymentMapper;
import com.springboot.hospital.model.Appointment;
import com.springboot.hospital.model.Payment;
import com.springboot.hospital.repository.AppointmentRepository;
import com.springboot.hospital.repository.PaymentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final AppointmentRepository appointmentRepository;

    public void insert(long appointmentId, @Valid PaymentReqDto dto) {
        // Step 1: Fetch Appointment using given appointmentId
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment id invalid"));

        // Step 2: Map dto to entity
        Payment payment = PaymentMapper.convertDtoToEntity(dto);

        // Step 3: Attach appointment to payment
        payment.setAppointment(appointment);

        // Step 4: Save payment in DB
        paymentRepository.save(payment);
    }

    public List<PaymentRespDto> getByAppointmentId(long appointmentId) {
        List<Payment> list = paymentRepository.findByAppointmentId(appointmentId);

        return list
                .stream()
                .map(PaymentMapper::convertEntityToDto)
                .toList();
    }

    public void markStatus(String transactionId, PaymentStatus status) {
        Payment payment = paymentRepository.getByTransactionId(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction id invalid"));

        payment.setPaymentStatus(status);

        paymentRepository.save(payment);
    }
}
