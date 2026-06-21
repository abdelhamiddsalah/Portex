package com.example.Project.Agents.Entities;
import com.example.Project.enums.AgentRole;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity

public class Agent {

    private Long id;

    private String fullName;

    private String email;

    @Enumerated(EnumType.STRING)
    private AgentRole role;

    private Long hubId;

    private boolean isActive;
}