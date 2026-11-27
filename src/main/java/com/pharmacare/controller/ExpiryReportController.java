package com.pharmacare.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pharmacare.entity.Batch;
import com.pharmacare.service.BatchService;

@RestController
@RequestMapping("/api/batches")
public class ExpiryReportController {

	private final BatchService batchService;
	
	public ExpiryReportController(BatchService batchService) {
		this.batchService = batchService;
	}
	
	@GetMapping("/expired")
	public List<Batch> getExpiredBatches() {
		return batchService.getExpiredBatches();
	}
	@GetMapping("/expiring-soon")
	public List<Batch> getExpiringSoonBatches() {
		return batchService.getExpiringSoonBatches();
	}
}
