package com.example.Project.route.entites;

import com.example.Project.enums.RouteStatus;
import com.example.Project.enums.TransportMode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDateTime;

@Entity

public class Route {


    private Long id;

    // ترتيب المرحلة داخل الرحلة

    private Integer sequenceOrder;



    @Enumerated(EnumType.STRING)

    private TransportMode mode;

    @Enumerated(EnumType.STRING)
    private RouteStatus status;

    private LocalDateTime estimatedDeparture;

    private LocalDateTime actualArrival;
}