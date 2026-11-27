package com.pharmacare.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.pharmacare.dto.LowStockResponse;
import com.pharmacare.entity.Medicine;
import com.pharmacare.exception.MedicineNotFoundException;
import com.pharmacare.repository.MedicineRepository;

@Service
public class MedicineService {

	private final MedicineRepository medicineRepository;
	private final BatchService batchService;
	
	//constructor injection
	public MedicineService(MedicineRepository medicineRepository, BatchService batchService) {
		this.medicineRepository = medicineRepository;
		this.batchService = batchService;
	}
	
	public Medicine saveMedicine(Medicine medicine) {
		return medicineRepository.save(medicine);
	}
	
	public List<Medicine> getAllMedicines() {
		//return medicineRepository.findAll();
		return medicineRepository.findByActiveTrue();
	}
	
	public Medicine getMedicineById(Long id) {
		return medicineRepository.findById(id)
				.orElseThrow(() -> new MedicineNotFoundException("Medicine not found with id: "+id));
	}
	
	public Medicine updateMedicine(Long id, Medicine updatedMedicine) {
		
		Medicine existingMedicine = getMedicineById(id);
		
		existingMedicine.setName(updatedMedicine.getName());
		existingMedicine.setCategory(updatedMedicine.getCategory());
		existingMedicine.setStrength(updatedMedicine.getStrength());
		existingMedicine.setForm(updatedMedicine.getForm());
		existingMedicine.setManufacturerName(updatedMedicine.getManufacturerName());
		existingMedicine.setReorderLevel(updatedMedicine.getReorderLevel());
		existingMedicine.setActive(updatedMedicine.getActive());
		
		return medicineRepository.save(existingMedicine);
	}
	
	public void deleteMedicine(Long id) {
		Medicine medicine = getMedicineById(id);
		medicine.setActive(false);  //previously it is only :-
		medicineRepository.save(medicine);  //medicineRepository.delete(medicine);
	}
	
	public List<LowStockResponse> getLowStockMedicines() {
		List<Medicine> medicines = medicineRepository.findByActiveTrue();
		List<LowStockResponse> lowStockMedicines = new ArrayList<>();
		for (Medicine medicine : medicines) {
			Integer saleableStock = batchService.getSaleableStock(medicine.getId());
			if (saleableStock<medicine.getReorderLevel()) {
				LowStockResponse response = new LowStockResponse(medicine.getName(),
						                                         saleableStock,
						                                         medicine.getReorderLevel());
				lowStockMedicines.add(response);
			}
		}
		return lowStockMedicines;
	}
}
