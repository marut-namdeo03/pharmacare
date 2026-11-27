package com.pharmacare.controller;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.pharmacare.dto.LowStockResponse;
import com.pharmacare.entity.Medicine;
import com.pharmacare.service.MedicineService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.DeleteMapping;

///@RestController tells Spring that this class handles REST API requests and returns response data.
@RestController  
@RequestMapping("/api/medicines") //@RequestMapping("/api/medicines") defines the common URL path for this controller
public class MedicineController {

	private final MedicineService medicineService;
	
	public MedicineController(MedicineService medicineService) {
		this.medicineService = medicineService;
	}
	
	@PostMapping
	public Medicine addMedicine(@RequestBody Medicine medicine) {
		return medicineService.saveMedicine(medicine);
	}
	
	@GetMapping
	public List<Medicine> getAllMedicines() {
		return medicineService.getAllMedicines();
	}
	
	@GetMapping("/{id}")
	public Medicine getMedicineById(@PathVariable Long id) {
		return medicineService.getMedicineById(id);
	}
	
	@GetMapping("/low-stock")
	public List<LowStockResponse> getLowStockMedicines() {
		return medicineService.getLowStockMedicines();
	}
	
	@PutMapping("/{id}")
	public Medicine updateMedicine(
									@PathVariable Long id,
									@RequestBody Medicine medicine) {
		return medicineService.updateMedicine(id, medicine);
	}
	
	@DeleteMapping("/{id}")
	public String deleteMedicine(@PathVariable Long id) {
		medicineService.deleteMedicine(id);
		return "Medicine deleted successfully";
	}
}
