package com.micro_example2.inventory_service.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro_example2.inventory_service.dto.InventoryResponseDto;
import com.micro_example2.inventory_service.model.Inventory;
import com.micro_example2.inventory_service.repository.InventoryRepository;

@Service
public class InventoryService {
	
	@Autowired
	InventoryRepository inventoryRepository;
	
	public InventoryResponseDto getInventoryBarcodes(Long orderKey) {
		List<Inventory> inventories = inventoryRepository.findAllByOrderOrderKey(orderKey);
		List<String> barcodes= inventories.stream().map(Inventory :: getBarcode).filter(Objects :: nonNull).toList();
		InventoryResponseDto responseDto = new InventoryResponseDto(barcodes);
		return responseDto;
	}
}
