package com.example.Project.addresses.dto;

import jakarta.validation.constraints.*;

public class CreateAddressRequest {

    @NotNull(message = "Customer id is required")
    @Positive(message = "Customer id must be positive")
    private Long customerId;

    @NotBlank(message = "Label is required")
    @Size(min = 2, max = 50,
            message = "Label must be between 2 and 50 characters")
    private String label;

    @NotBlank(message = "Street is required")
    @Size(min = 3, max = 255,
            message = "Street must be between 3 and 255 characters")
    private String street;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100,
            message = "City must be between 2 and 100 characters")
    private String city;

    @NotBlank(message = "Country is required")
    @Size(min = 2, max = 100,
            message = "Country must be between 2 and 100 characters")
    private String country;

    @NotNull(message = "Postal code is required")
    @Positive(message = "Postal code must be positive")
    private Integer postalCode;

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

    // getters & setters
}