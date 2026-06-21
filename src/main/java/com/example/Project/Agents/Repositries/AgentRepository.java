package com.example.Project.Agents.Repositries;

import com.example.Project.Agents.Entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRepository extends JpaRepository<Agent,Long> {
}
