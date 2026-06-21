package com.example.Project.Agents.Dtos;

import com.example.Project.enums.AgentRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateAgentRequest {

    @NotBlank
    private String fullName;

    @Email
    @NotBlank
    private String email;

    @NotNull
    private AgentRole role;

    @NotNull
    private Long hubId;

    private boolean isActive = true;
}