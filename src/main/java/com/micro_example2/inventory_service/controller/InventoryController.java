package com.micro_example2.inventory_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro_example2.inventory_service.dto.InventoryResponseDto;
import com.micro_example2.inventory_service.service.InventoryService;

@RestController
@RequestMapping("/inventory/api/v1")
public class InventoryController {

	@Autowired
	InventoryService inventoryService;
	
	@GetMapping("/barcodes/{orderKey}")
	public ResponseEntity<InventoryResponseDto> getInventoryBarcode(@PathVariable Long orderKey) {
		return ResponseEntity.ok(inventoryService.getInventoryBarcodes(orderKey));
	}
}
