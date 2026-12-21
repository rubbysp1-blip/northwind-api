package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;

import com.pluralsight.northwindapi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> (ResponseEntity.notFound().build()));
//        Optional<Product> product =productService.getProductById(id);
//        if(product.isPresent()){
//            return ResponseEntity.ok(product.get());
//        }
//        return (ResponseEntity.notFound().build());
    }

    @GetMapping("/count")
    public long getProductCount(){
        return productService.getProductCount();
    }

    @GetMapping("/search")
    public List<Product> searchProduct(@RequestParam String name){
        return productService.searchProductByName(name);
    }

    @GetMapping("/category/{categoryId}")
    public List<Product> searchByCategory(@PathVariable int categoryId){
        return productService.getProductsByCategory(categoryId);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        Product savedProduct = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product product) {
        if (!productService.productExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Product updatedActor = productService.updateProduct(id, product);
        return ResponseEntity.ok(updatedActor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        if (!productService.productExists(id)) {
            return ResponseEntity.notFound().build();
        }
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
