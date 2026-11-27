package com.pharmacare.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pharmacare.dto.PurchaseItemRequest;
import com.pharmacare.dto.PurchaseRequest;
import com.pharmacare.entity.Batch;
import com.pharmacare.entity.Medicine;
import com.pharmacare.entity.Purchase;
import com.pharmacare.entity.PurchaseItem;
import com.pharmacare.entity.Supplier;
import com.pharmacare.repository.BatchRepository;
import com.pharmacare.repository.MedicineRepository;
import com.pharmacare.repository.PurchaseItemRepository;
import com.pharmacare.repository.PurchaseRepository;
import com.pharmacare.repository.SupplierRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseService {

	private final PurchaseRepository purchaseRepository;
	private final PurchaseItemRepository purchaseItemRepository;
	private final MedicineRepository medicineRepository;
	private final SupplierRepository supplierRepository;
	private final BatchRepository batchRepository;
	
	//contructor injection
	public PurchaseService(PurchaseRepository purchaseRepository,
							PurchaseItemRepository purchaseItemRepository,
							MedicineRepository medicineRepository,
							SupplierRepository supplierRepository,
							BatchRepository batchRepository) {
		this.purchaseRepository = purchaseRepository;
		this.purchaseItemRepository = purchaseItemRepository;
		this.medicineRepository = medicineRepository;
		this.batchRepository = batchRepository;
		this.supplierRepository = supplierRepository;
	}
	
	@Transactional
	public Purchase createPurchase(PurchaseRequest request) {
		Supplier supplier = supplierRepository.findById(request.getSupplierId())
							.orElseThrow(() -> new RuntimeException("Supplier not found"));
		Purchase purchase = new Purchase();
		
		purchase.setPurchaseNumber("PUR-" + System.currentTimeMillis());
		
		purchase.setSupplier(supplier);
		purchase.setInvoiceNumber(request.getInvoiceNumber());
		purchase.setPurchaseDate(request.getPurchaseDate());
		purchase.setTotalAmount(BigDecimal.ZERO);
		purchase = purchaseRepository.save(purchase);
		
		BigDecimal totalAmount = BigDecimal.ZERO;
		for (PurchaseItemRequest item : request.getItems()) {
			Medicine medicine = medicineRepository.findById(item.getMedicineId())
					      		.orElseThrow(() -> new RuntimeException("Medicine not found"));
			if(!item.getExpiryDate().isAfter(item.getManufacturingDate())) {
				throw new IllegalArgumentException(
						"Expiry date must be after manufacturing date");
			}
			
			PurchaseItem purchaseItem = new PurchaseItem();
			
			purchaseItem.setPurchase(purchase);
			purchaseItem.setMedicine(medicine);
			purchaseItem.setQuantity(item.getQuantity());
			purchaseItem.setUnitPurchasePrice(item.getUnitPurchasePrice());
			
			BigDecimal lineTotal = item.getUnitPurchasePrice()
			        .multiply(BigDecimal.valueOf(item.getQuantity()));

			purchaseItem.setLineTotal(lineTotal);
			purchaseItemRepository.save(purchaseItem);
			
			Batch batch = new Batch();
			batch.setMedicine(medicine);
			batch.setPurchaseItem(purchaseItem);
			batch.setBatchNumber(item.getBatchNumber());
			batch.setManufacturingDate(item.getManufacturingDate());
			batch.setExpiryDate(item.getExpiryDate());
			batch.setQuantityReceived(item.getQuantity());
			batch.setAvailableQuantity(item.getQuantity());
			
			batchRepository.save(batch);
			totalAmount = totalAmount.add(lineTotal);
		}
		
		purchase.setTotalAmount(totalAmount);
		purchase = purchaseRepository.save(purchase);
		
		return purchase;
	}
	
	public List<Purchase> getAllPurchases() {
		return purchaseRepository.findAll();
	}
	
	public Purchase getPurchaseById(Long id) {
		return purchaseRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Purchase not found with id: "+id));
	}
}
