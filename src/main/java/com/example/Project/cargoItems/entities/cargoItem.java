package com.example.Project.cargoItems.entities;

import jakarta.persistence.Entity;

@Entity
public class cargoItem {
    private long id;
    private String description;
    private int shipment_id;
    private double weight_kg;
    private boolean is_hazardous;
    private boolean is_fragile;
    private Double lengthCm;

    private Double widthCm;

    private Double heightCm;
}
