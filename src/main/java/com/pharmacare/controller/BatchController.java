package com.pharmacare.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pharmacare.entity.Batch;
import com.pharmacare.service.BatchService;

@RestController
@RequestMapping("/api/medicines/{medicineId}/batches")
public class BatchController {
	
	private final BatchService batchService;
	
	//constructor injection
	public BatchController(BatchService batchService) {
		this.batchService = batchService;
	}
	
	@PostMapping
	public Batch addBatch(@PathVariable Long medicineId, @RequestBody Batch batch) {
		return batchService.saveBatch(medicineId, batch);
	}
	
	@GetMapping
	public List<Batch> getBatchesByMedicineId(@PathVariable Long medicineId) {
		return batchService.getBatchesByMedicineId(medicineId);
	}
	
	@GetMapping("/{batchId}")
	public Batch getBatchByBatchId(@PathVariable Long medicineId,
									@PathVariable Long batchId) {
		return batchService.getBatchById(medicineId, batchId);
	}
	
	@GetMapping("/saleable-stock")
	public Integer getSaleableStock(@PathVariable Long medicineId) {
		return batchService.getSaleableStock(medicineId);
	}
	
}
