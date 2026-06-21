package com.example.Project.driverCrew.entites;

import com.example.Project.enums.CrewStatus;
import com.example.Project.enums.LicenseType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity

public class DriverCrew {


    private Long id;

    private String fullName;

    private String licenseNumber;

    @Enumerated(EnumType.STRING)
    private LicenseType licenseType;



    @Enumerated(EnumType.STRING)
    private CrewStatus status;
}