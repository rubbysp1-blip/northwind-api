package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.ProductRepository;
import jakarta.websocket.Session;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

//    @GetMapping("/{id}")
//    public Product getProductById(@PathVariable int id){
//        return productRepository.findById(id).orElse(null);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productRepository.findById(id);

        if(product.isPresent()){
            return ResponseEntity.ok(product.get());
        }
        return (ResponseEntity.notFound().build());
    }

    @GetMapping("/count")
    public int getProductCount(){

        return 0;
    }

    @GetMapping("/search")
    public Product getProductByName(@RequestParam String name){
        return null;
    }

//    @PostMapping
//    public Product addProduct(@RequestBody Product product){
//        product.setProductId(products.size() + 1);
//        products.add(product);
//        return product;
//    }
}
