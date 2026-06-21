package com.example.Project.Invoices.Entities;

import com.example.Project.Payments.Entities.Payment;
import com.example.Project.enums.InvoiceStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
public class Invoice {


    private Long id;

    private String invoiceNumber;

    private BigDecimal baseCost;

    private BigDecimal fuelSurcharge;
    private BigDecimal insuranceFee;
    private BigDecimal hazmatFee;

    private BigDecimal totalAmount;

    private String currency;

    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

    private List<Payment> payments;
}