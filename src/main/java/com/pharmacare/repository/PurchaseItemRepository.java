package com.pharmacare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pharmacare.entity.PurchaseItem;

public interface PurchaseItemRepository extends JpaRepository<PurchaseItem, Long> {

}
