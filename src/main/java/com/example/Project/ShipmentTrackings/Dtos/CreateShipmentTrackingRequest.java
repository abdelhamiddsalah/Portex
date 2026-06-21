package com.example.Project.ShipmentTrackings.Dtos;

import com.example.Project.enums.TrackingEventType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CreateShipmentTrackingRequest {

    @NotNull
    private Long shipmentId;

    @NotNull
    private Long hubId;

    @NotNull
    private TrackingEventType eventType;

    @Size(max = 1000)
    private String description;

    private Double lat;

    private Double lng;

    @NotNull
    private LocalDateTime eventTime;
}