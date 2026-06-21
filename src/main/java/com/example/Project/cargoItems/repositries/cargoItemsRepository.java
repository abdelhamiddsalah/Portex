package com.example.Project.cargoItems.repositries;

import com.example.Project.cargoItems.entities.cargoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface cargoItemsRepository extends JpaRepository<cargoItem,Long> {
}
