package com.example.Project.CustomClearances.Entities;
import com.example.Project.enums.ClearanceStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class CustomClearance {

    private Long id;

    private Long shipmentId;

    private String country;

    @Enumerated(EnumType.STRING)
    private ClearanceStatus status;

    private String hsCode;

    private BigDecimal dutyAmount;

    private BigDecimal taxAmount;

    private LocalDateTime clearedAt;
}