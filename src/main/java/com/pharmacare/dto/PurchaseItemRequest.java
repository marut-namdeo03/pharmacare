package com.pharmacare.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class PurchaseItemRequest {

	@NotNull(message="Medicine ID is required")
	@Positive(message = "Medicine ID must be greater than zero")
	private Long medicineId;
	
	@NotNull (message = "quantity is required")
	@Positive (message = "quantity must be greater than zero")
	private Integer quantity;
	
	@NotNull(message="Unit purchase price is required")
	@PositiveOrZero(message="Unit purchase price should not be negative")
	private BigDecimal unitPurchasePrice;
	
	@NotBlank(message = "Invoice number is required")
	private String batchNumber;
	
	@NotNull(message="manufcturing date is required")
	private LocalDate manufacturingDate;
	
	@NotNull(message="expiry date is required")
	private LocalDate expiryDate;
	
	public LocalDate getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	public String getBatchNumber() {
		return batchNumber;
	}
	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}
	
	public LocalDate getManufacturingDate() {
		return manufacturingDate;
	}
	public void setManufacturingDate(LocalDate manufacturingDate) {
		this.manufacturingDate = manufacturingDate;
	}
	
	public Long getMedicineId() {
		return medicineId;
	}
	public void setMedicineId(Long medicineId) {
		this.medicineId = medicineId;
	}
	
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	public BigDecimal getUnitPurchasePrice() {
		return unitPurchasePrice;
	}
	public void setUnitPurchasePrice(BigDecimal unitPurchasePrice) {
		this.unitPurchasePrice = unitPurchasePrice;
	}
}
