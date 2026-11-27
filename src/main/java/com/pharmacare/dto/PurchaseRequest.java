package com.pharmacare.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PurchaseRequest {
	
	@NotNull(message="supplier ID is required")
	@Positive(message="supplier ID should be greater than zero")
	private Long supplierId;
	
	@NotBlank(message="invoice number is required")
	private String invoiceNumber;
	
	@NotNull(message="Purchase date is required")
	private LocalDate purchaseDate;
	
	//one purchase can contain multiple medicines so 
	//to hold all the items in one purchase
	@NotEmpty(message="Purchase must contain atleast one item")
	@Valid
	private List<PurchaseItemRequest> items;
	
	public List<PurchaseItemRequest> getItems() {
		return items;
	}
	public void setItems(List<PurchaseItemRequest> items) {
		this.items = items;
	}
	
	public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}
	
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	
	public LocalDate getPurchaseDate() {
		return purchaseDate;
	}
	public void setPurchaseDate(LocalDate purchaseDate) {
		this.purchaseDate = purchaseDate;
	}
}
