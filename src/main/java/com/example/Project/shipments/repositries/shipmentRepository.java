package com.example.Project.shipments.repositries;

import com.example.Project.shipments.entities.shipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface shipmentRepository extends JpaRepository<shipment,Long> {
}
