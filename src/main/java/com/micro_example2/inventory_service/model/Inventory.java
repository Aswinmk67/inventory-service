package com.micro_example2.inventory_service.model;

import java.time.LocalDateTime;

import com.micro_example2.inventory_service.modelutils.BookingStatus;
import com.micro_example2.inventory_service.modelutils.MaterialStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Inventory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long inventoryId;
	
	@Column(unique = true)
	@NotNull
	private String barcode;
	
	private String materialCode;
	@Enumerated(EnumType.STRING)
	private MaterialStatus materialStatus;
	private String materialDescription;
	private LocalDateTime dateOfManufacture;
	private LocalDateTime dateOfExpiry;
	private double avlailableQuantity;
	private double producedQuantity;
	private double bookingQuantity;
	private Long bookingId;
	@Enumerated(EnumType.STRING)
	private BookingStatus bookingStatus;
	private LocalDateTime bookedTime;
	
	@ManyToOne
	@JoinColumn(name = "order_key", nullable = false)
	private WorkOrder order; 
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
		bookingStatus = BookingStatus.NEW;
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
	
	public String getBarcode() {
		return barcode;
	}
}
