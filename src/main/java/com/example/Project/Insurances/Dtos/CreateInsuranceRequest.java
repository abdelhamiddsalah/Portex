package com.example.Project.Insurances.Dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateInsuranceRequest {

    @NotNull
    private Long shipmentId;

    @NotBlank
    private String policyNumber;

    @NotBlank
    private String provider;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal coverageAmount;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal premiumPaid;

    private LocalDate validUntil;
}