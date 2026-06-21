package com.example.Project.hubs.dtos;

import com.example.Project.enums.HubType;
import jakarta.validation.constraints.*;

public class CreateHubRequest {

    @NotBlank(message = "Hub name is required")
    @Size(min = 2, max = 100,
            message = "Hub name must be between 2 and 100 characters")
    private String name;

    @NotNull(message = "Hub type is required")
    private HubType type;

    @NotBlank(message = "City is required")
    @Size(max = 100)
    private String city;

    @NotBlank(message = "Country is required")
    @Size(max = 100)
    private String country;

    @NotBlank(message = "IATA code is required")
    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "IATA code must contain exactly 3 uppercase letters"
    )
    private String iataCode;

    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0",
            message = "Latitude must be >= -90")
    @DecimalMax(value = "90.0",
            message = "Latitude must be <= 90")
    private Double lat;

    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0",
            message = "Longitude must be >= -180")
    @DecimalMax(value = "180.0",
            message = "Longitude must be <= 180")
    private Double lng;

    private boolean active;

    // getters & setters
}