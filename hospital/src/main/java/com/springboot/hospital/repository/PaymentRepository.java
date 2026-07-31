package com.springboot.hospital.repository;

import com.springboot.hospital.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByAppointmentId(long appointmentId);

    @Query("""
            select p
            from Payment p
            where p.transactionId = ?1
            """)
    Optional<Payment> getByTransactionId(String transactionId);
}
