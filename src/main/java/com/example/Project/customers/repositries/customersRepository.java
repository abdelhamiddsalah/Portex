package com.example.Project.customers.repositries;

import com.example.Project.customers.entities.customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface customersRepository extends JpaRepository<customer,Long> {
}
