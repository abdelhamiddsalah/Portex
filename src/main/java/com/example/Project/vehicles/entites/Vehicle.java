package com.example.Project.vehicles.entites;

import com.example.Project.enums.TransportMode;
import com.example.Project.enums.VehicleStatus;
import com.example.Project.enums.VehicleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity

public class Vehicle {


    private Long id;

    @Enumerated(EnumType.STRING)

    private VehicleType type;

    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    private TransportMode mode;

    private Double maxWeightKg;

    private Double maxVolumeM3;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;
}