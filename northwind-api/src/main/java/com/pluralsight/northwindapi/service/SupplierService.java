package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Optional<Supplier> getSupplierById(int id) {
        return supplierRepository.findById(id);
    }

    public Long getSupplierCount(){
        return supplierRepository.count();
    }

    public Supplier addSupplier(Supplier supplier){
        return supplierRepository.save(supplier);
    }

    public List<Supplier> getCompanyByName(String name){
        return supplierRepository.findByCompanyNameContainingIgnoreCase(name);
    }

    public boolean supplierExist(int id){
        return supplierRepository.existsById(id);
    }

    public Supplier updateSupplier(int id, Supplier supplier){
        supplier.setSupplierId(id);
        return supplierRepository.save(supplier);
    }

    public void deleteSupplier(int id) {
        supplierRepository.deleteById(id);
    }
}
