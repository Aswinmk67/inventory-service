package com.micro_example2.inventory_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro_example2.inventory_service.model.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
	List<Inventory> findAllByOrderOrderKey(Long orderKey);
}
