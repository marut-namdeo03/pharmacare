package com.pharmacare.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pharmacare.dto.PurchaseRequest;
import com.pharmacare.entity.Purchase;
import com.pharmacare.service.PurchaseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

	private final PurchaseService purchaseService;
	
	public PurchaseController(PurchaseService purchaseService) {
		this.purchaseService = purchaseService;
	}
	
	@PostMapping
	public Purchase createPurchase(@Valid @RequestBody PurchaseRequest request) {
		return purchaseService.createPurchase(request);
	}
	
	@GetMapping
	public List<Purchase> getAllPurchases() {
		return purchaseService.getAllPurchases();
	}
	@GetMapping("/{id}")
	public Purchase getPurchaseById(@PathVariable Long id) {
		return purchaseService.getPurchaseById(id);
	}
}
