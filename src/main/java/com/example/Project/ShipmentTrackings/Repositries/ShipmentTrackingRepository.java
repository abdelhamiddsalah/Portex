package com.example.Project.ShipmentTrackings.Repositries;

import com.example.Project.ShipmentTrackings.Entities.ShipmentTracking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentTrackingRepository extends JpaRepository<ShipmentTracking,Long> {
}
