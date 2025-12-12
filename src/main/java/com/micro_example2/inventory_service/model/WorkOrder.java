package com.micro_example2.inventory_service.model;

import java.time.LocalDateTime;

import com.micro_example2.inventory_service.modelutils.OrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Entity
@Data
public class WorkOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long orderKey;
	
	private String recipeName;
	private String bomName;
	
	@Enumerated(EnumType.STRING)
	private OrderStatus orderStatus;	// 	enum - STARTED, RUNNING, COMPLETED
	
	@ManyToOne
	@JoinColumn(name = "bom_id")
	private Bom bom;			// from BOM Class
	
	@OneToOne
    @JoinColumn(name = "plan_id", unique = true)
    private ProductionPlan plan;
	
	private Long plannedQty;
	private Long producedQty;
	private String assignedArea;
	private String machineNo;	
	private LocalDateTime createdAt;
	private String createdBy;	//Operator who selected for Running or downloaded.
	private LocalDateTime updatedAt;
	
	@PrePersist
	protected void onCreate() {
		createdAt =  LocalDateTime.now();
		orderStatus = OrderStatus.STARTED;
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}
