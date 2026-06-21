package com.example.Project.vehicles.dtos;

import com.example.Project.enums.TransportMode;
import com.example.Project.enums.VehicleStatus;
import com.example.Project.enums.VehicleType;
import jakarta.validation.constraints.*;

public class CreateVehicleRequest {

    @NotNull(message = "Vehicle type is required")
    private VehicleType type;

    @NotBlank(message = "Registration number is required")
    @Size(min = 3, max = 30,
            message = "Registration number must be between 3 and 30 characters")
    private String registrationNumber;

    @NotNull(message = "Transport mode is required")
    private TransportMode mode;

    @NotNull(message = "Max weight is required")
    @Positive(message = "Max weight must be greater than 0")
    private Double maxWeightKg;

    @NotNull(message = "Max volume is required")
    @Positive(message = "Max volume must be greater than 0")
    private Double maxVolumeM3;

    @NotNull(message = "Vehicle status is required")
    private VehicleStatus status;

    // getters & setters
}