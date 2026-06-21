package com.example.Project.addresses.repositries;

import com.example.Project.addresses.entites.address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface addressRepository extends JpaRepository<address,Long> {
}
