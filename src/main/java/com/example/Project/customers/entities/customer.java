package com.example.Project.customers.entities;

import com.example.Project.enums.CustomerType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class customer {
private long id;
private String full_name;
private String email;
private String phone;
@Enumerated(EnumType.STRING)
private CustomerType type;
private String company_name;
private int tax_number;
}
