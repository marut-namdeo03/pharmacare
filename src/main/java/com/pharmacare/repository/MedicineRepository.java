package com.pharmacare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pharmacare.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {

	List<Medicine> findByActiveTrue();
}
