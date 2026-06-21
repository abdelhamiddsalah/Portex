package com.example.Project.driverCrew.dtos;

import com.example.Project.enums.CrewStatus;
import com.example.Project.enums.LicenseType;
import jakarta.validation.constraints.*;

public class CreateDriverCrewRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 100,
            message = "Full name must be between 3 and 100 characters")
    private String fullName;

    @NotBlank(message = "License number is required")
    @Size(min = 5, max = 50,
            message = "License number must be between 5 and 50 characters")
    private String licenseNumber;

    @NotNull(message = "License type is required")
    private LicenseType licenseType;

    @NotNull(message = "Status is required")
    private CrewStatus status;

    // getters & setters
}