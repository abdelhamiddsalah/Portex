package com.example.Project.vehicles.repositries;

import com.example.Project.vehicles.entites.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {
}
