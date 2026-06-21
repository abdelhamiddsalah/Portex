package com.example.Project.addresses.entites;
import jakarta.persistence.Entity;

@Entity
public class Address {
    private Long id;
    private long customer_id;
    private String label;
    private String street;
    private String city;
    private String country;
    private int postal_code;
    private Double lat;

    private Double lng;
}
