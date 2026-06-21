package com.example.Project.cargoItems.dtos;

import jakarta.validation.constraints.*;

public class CreateCargoItemRequest {

    @NotBlank(message = "Description is required")
    @Size(min = 3, max = 500,
            message = "Description must be between 3 and 500 characters")
    private String description;

    @NotNull(message = "Shipment id is required")
    @Positive(message = "Shipment id must be positive")
    private Long shipmentId;

    @Positive(message = "Weight must be greater than zero")
    private Double weightKg;

    private boolean hazardous;

    private boolean fragile;

    @Positive(message = "Length must be greater than zero")
    private Double lengthCm;

    @Positive(message = "Width must be greater than zero")
    private Double widthCm;

    @Positive(message = "Height must be greater than zero")
    private Double heightCm;

    // getters & setters
}