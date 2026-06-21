package com.example.Project.CustomClearances.Dtos;
import com.example.Project.enums.ClearanceStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreateCustomClearanceRequest {

    @NotNull
    private Long shipmentId;

    @NotBlank
    private String country;

    @NotNull
    private ClearanceStatus status;

    @NotBlank
    private String hsCode;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal dutyAmount;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal taxAmount;

    private LocalDateTime clearedAt;
}