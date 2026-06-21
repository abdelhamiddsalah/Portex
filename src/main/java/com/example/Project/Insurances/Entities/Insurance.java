package com.example.Project.Insurances.Entities;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Insurance {


    private Long id;

    private Long shipmentId;

    private String policyNumber;

    private String provider;

    private BigDecimal coverageAmount;

    private BigDecimal premiumPaid;

    private LocalDate validUntil;
}