package com.pharmacare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pharmacare.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long>{

}
