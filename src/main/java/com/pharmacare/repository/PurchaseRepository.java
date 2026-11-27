package com.pharmacare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pharmacare.entity.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
	
	
}
