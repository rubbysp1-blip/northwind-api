package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.SupplierRepository;
import com.pluralsight.northwindapi.service.SupplierService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<Supplier> getAllSuppliers(){
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable int id) {
        Optional<Supplier> product = supplierService.getSupplierById(id);

        if(product.isPresent()){
            return ResponseEntity.ok(product.get());
        }
        return (ResponseEntity.notFound().build());
    }

    @GetMapping("/count")
    public long getSuppliersCount(){
        return supplierService.getSupplierCount();
    }

    @GetMapping("/search")
    public Supplier getProductByName(@RequestParam String name){
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        for(Supplier supplier : suppliers){
            if(supplier.getCompanyName().toLowerCase().contains(name)){
                return supplier;
            }
        }
        return null;
    }
}
