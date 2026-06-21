package com.example.Project.shipments.entities;

import com.example.Project.enums.ShipmentStatus;
import com.example.Project.enums.TransportMode;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class shipment {
    private long id;
    private int tracking_number;
    private int sender_id;
    private int receiver_id;

    @Enumerated(EnumType.STRING)
    private TransportMode transport_mode;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;
    private double total_weight;
    private double declared_value;
}
