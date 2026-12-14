package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.SupplierRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierRepository supplierRepository;

    public SupplierController(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    @GetMapping
    public List<Supplier> getAllSuppliers(){
        return supplierRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable int id) {
        Optional<Supplier> product = supplierRepository.findById(id);

        if(product.isPresent()){
            return ResponseEntity.ok(product.get());
        }
        return (ResponseEntity.notFound().build());
    }

    @GetMapping("/count")
    public long getSuppliersCount(){
        List<Supplier> suppliers = supplierRepository.findAll();
        if(!suppliers.isEmpty()){
            return suppliers.size();
        }
        return 0;
    }

    @GetMapping("/search")
    public Supplier getProductByName(@RequestParam String name){
        List<Supplier> suppliers = supplierRepository.findAll();
        for(Supplier supplier : suppliers){
            if(supplier.getCompanyName().toLowerCase().contains(name)){
                return supplier;
            }
        }
        return null;
    }
}
