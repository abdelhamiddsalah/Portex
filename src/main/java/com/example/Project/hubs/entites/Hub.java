package com.example.Project.hubs.entites;

import com.example.Project.enums.HubType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class Hub {

    @Id
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private HubType type;

    private String city;

    private String country;

    private String iataCode;

    private Double lat;

    private Double lng;

    private boolean active;
}