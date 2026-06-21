package com.example.Project.route.dtos;

import com.example.Project.enums.RouteStatus;
import com.example.Project.enums.TransportMode;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class CreateRouteRequest {

    @NotNull(message = "Sequence order is required")
    @Min(value = 1, message = "Sequence order must be >= 1")
    private Integer sequenceOrder;

    @NotNull(message = "Transport mode is required")
    private TransportMode mode;

    @NotNull(message = "Route status is required")
    private RouteStatus status;

    @NotNull(message = "Estimated departure is required")
    @FutureOrPresent(message = "Estimated departure must be in the present or future")
    private LocalDateTime estimatedDeparture;

    @Future(message = "Actual arrival must be in the future")
    private LocalDateTime actualArrival;

    // getters & setters
}