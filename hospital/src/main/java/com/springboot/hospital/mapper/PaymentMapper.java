package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.PaymentReqDto;
import com.springboot.hospital.dto.response.PaymentRespDto;
import com.springboot.hospital.model.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public static Payment convertDtoToEntity(PaymentReqDto dto) {
        Payment payment = new Payment();
        payment.setAmount(dto.amount());
        payment.setPaymentMode(dto.paymentMode());
        payment.setTransactionId(dto.transactionId());
        return payment;
    }

    public static PaymentRespDto convertEntityToDto(Payment payment) {
        return new PaymentRespDto(
                payment.getId(),
                payment.getAppointment().getId(),
                payment.getAmount(),
                payment.getPaymentMode(),
                payment.getTransactionId(),
                payment.getPaymentDate(),
                payment.getPaymentStatus()
        );
    }
}
