package com.pharmacare.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import com.pharmacare.repository.BatchRepository;
import com.pharmacare.repository.MedicineRepository;
import com.pharmacare.entity.Batch;
import com.pharmacare.entity.Medicine;

@Service
public class BatchService {
	
	private final BatchRepository batchRepository;
	private final MedicineRepository medicineRepository;
	
	public BatchService(BatchRepository batchRepository,
						MedicineRepository medicineRepository) {
		this.batchRepository = batchRepository;
		this.medicineRepository = medicineRepository;
	}
	
	public Batch saveBatch(Long medicineId, Batch batch) {
		Medicine medicine = medicineRepository.findById(medicineId)
							.orElseThrow(() -> new RuntimeException("Medicine not found"));
		batch.setMedicine(medicine);
		return batchRepository.save(batch);
	}
	
	public List<Batch> getBatchesByMedicineId(Long medicineId) {
		return batchRepository.findByMedicineId(medicineId);
	}
	
	public Batch getBatchById(Long medicineId, Long batchId) {
		Batch batch = batchRepository.findById(batchId)
						.orElseThrow(() -> new RuntimeException("Batch not found"));
		if(!batch.getMedicine().getId().equals(medicineId)) {
			throw new RuntimeException("Batch does not belong to this medicine");
		}
		return batch;
	}
	
	public Integer getSaleableStock(Long medicineId) {
		List<Batch> batches = batchRepository
							.findByMedicineIdAndExpiryDateAfter(medicineId, LocalDate.now());
		int totalStock = 0;
		for(Batch batch : batches) {
			totalStock += batch.getAvailableQuantity();
		}
		return totalStock;
	}
	
	public List<Batch> getExpiredBatches() {
		return batchRepository.findByExpiryDateBefore(LocalDate.now());
	}
	
	public List<Batch> getExpiringSoonBatches() {
		LocalDate today = LocalDate.now();
		LocalDate next30Days = today.plusDays(30);
		
		return batchRepository.findByExpiryDateBetween(today, next30Days);
	}
}
