package com.pharmacare.dto;

public class LowStockResponse {
	
	private String medicineName;
	private Integer saleableStock;
	private Integer reorderLevel;
	
	public LowStockResponse() {}
	
	public LowStockResponse(String medicineName,
							Integer saleableStock,
							Integer reorderLevel) {
		this.medicineName = medicineName;
		this.saleableStock = saleableStock;
		this.reorderLevel = reorderLevel;
	}
	
	public Integer getReorderLevel() {
		return reorderLevel;
	}
	public void setReorderLevel(Integer reorderLevel) {
		this.reorderLevel = reorderLevel;
	}
	
	public Integer getSaleableStock() {
		return saleableStock;
	}
	public void setSaleableStock(Integer saleableStock) {
		this.saleableStock = saleableStock;
	}
	
	public String getMedicineName() {
		return medicineName;
	}
	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}
}
