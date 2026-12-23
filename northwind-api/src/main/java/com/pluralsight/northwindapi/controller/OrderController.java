package com.pluralsight.northwindapi.controller;


import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.service.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping()
    public List<Order> getAllOrders(){
        return orderService.getAllOrders();
    }

    @GetMapping("{id}")
    public ResponseEntity<Order> getProductById(@PathVariable int id) {
        Optional<Order> orders = orderService.getOrderId(id);
        return orders.map(ResponseEntity::ok).orElseGet(() -> (ResponseEntity.notFound().build()));
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> searchByCustomer(@PathVariable String customerId){
        return orderService.searchByCustomer(customerId);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Order> searchByEmployee(@PathVariable int employeeId){
        return orderService.searchByEmployee(employeeId);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<List<OrderDetail>> getOrderDetails(@PathVariable int id){
        List<OrderDetail> orderDetails = orderService.getOrderDetails(id);
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(orderDetails);
    }

    @PostMapping
    public ResponseEntity<Order> addProduct(@RequestBody Order order){
        Order savedOrder = orderService.addOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }

    @PostMapping("/with-details")
    public ResponseEntity<Order> addOrderWithDetails(@RequestBody OrderRequest orderRequest){
        try{
            Order order = orderService.addOrderWithDetails(orderRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(order);
        }catch(InvalidOrderException e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable int id, @RequestBody Order order) {
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Order updatedOrder = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable int id) {
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}

