package com.example.Project.Invoices.Dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


public class CreateInvoiceRequest {

    @NotBlank
    private String invoiceNumber;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal baseCost;

    @DecimalMin("0.0")
    private BigDecimal fuelSurcharge;

    @DecimalMin("0.0")
    private BigDecimal insuranceFee;

    @DecimalMin("0.0")
    private BigDecimal hazmatFee;

    @NotBlank
    private String currency;
}