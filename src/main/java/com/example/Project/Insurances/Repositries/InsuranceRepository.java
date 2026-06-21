package com.example.Project.Insurances.Repositries;

import com.example.Project.Insurances.Entities.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance,Long> {
}
