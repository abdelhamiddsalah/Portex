package com.example.Project.ShipmentTrackings.Entities;
import com.example.Project.enums.TrackingEventType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDateTime;

@Entity
public class ShipmentTracking {


    private Long id;

    private Long shipmentId;

    private Long hubId;

    @Enumerated(EnumType.STRING)
    private TrackingEventType eventType;

    private String description;

    private Double lat;

    private Double lng;

    private LocalDateTime eventTime;
}