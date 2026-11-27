package com.pharmacare.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pharmacare.entity.Batch;

public interface BatchRepository extends JpaRepository<Batch, Long>{
	
	List<Batch> findByMedicineId(Long medicineId);
	
	List<Batch> findByMedicineIdAndExpiryDateAfter(Long medicineId, LocalDate date);
	
	List<Batch> findByExpiryDateBefore(LocalDate date);
	
	List<Batch> findByExpiryDateBetween(LocalDate startDate, LocalDate endDate);
}
