package com.example.Project.Payments.Repositries;

import com.example.Project.Payments.Entities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
