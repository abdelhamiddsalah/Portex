package com.example.Project.shipments.dtos;

import com.example.Project.enums.ShipmentStatus;
import com.example.Project.enums.TransportMode;
import jakarta.validation.constraints.*;

public class CreateShipmentRequest {

    @NotNull(message = "Tracking number is required")
    @Positive(message = "Tracking number must be positive")
    private Long trackingNumber;

    @NotNull(message = "Sender id is required")
    @Positive(message = "Sender id must be positive")
    private Long senderId;

    @NotNull(message = "Receiver id is required")
    @Positive(message = "Receiver id must be positive")
    private Long receiverId;

    @NotNull(message = "Transport mode is required")
    private TransportMode transportMode;

    @NotNull(message = "Shipment status is required")
    private ShipmentStatus status;

    @NotNull(message = "Total weight is required")
    @Positive(message = "Total weight must be greater than 0")
    private Double totalWeight;

    @NotNull(message = "Declared value is required")
    @PositiveOrZero(message = "Declared value cannot be negative")
    private Double declaredValue;

    // getters & setters
}