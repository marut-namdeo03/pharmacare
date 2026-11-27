package com.pharmacare.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pharmacare.entity.Supplier;
import com.pharmacare.exception.SupplierNotFoundException;
import com.pharmacare.repository.SupplierRepository;

@Service
public class SupplierService {
	
	private final SupplierRepository supplierRepository;
	
	//constructor
	public SupplierService(SupplierRepository supplierRepository) {
		this.supplierRepository = supplierRepository;
	}
	
	public Supplier saveSupplier(Supplier supplier) {
		return supplierRepository.save(supplier);
	}
	
	public List<Supplier> getAllSuppliers() {
		return supplierRepository.findAll();
	}
	
	public Supplier getSupplierById(Long id) {
		return supplierRepository.findById(id).orElseThrow(() -> new SupplierNotFoundException("Supplier not found with id: "+id));
	}
	
	public Supplier updateSupplier(Long id, Supplier updatedSupplier) {
		
		Supplier existingSupplier = getSupplierById(id);
		
		existingSupplier.setSupplierName(updatedSupplier.getSupplierName());
		existingSupplier.setContactPerson(updatedSupplier.getContactPerson());
		existingSupplier.setAddress(updatedSupplier.getAddress());
		existingSupplier.setPhone(updatedSupplier.getPhone());
		existingSupplier.setEmail(updatedSupplier.getEmail());
		
		return supplierRepository.save(existingSupplier);
		
	}
	
}
