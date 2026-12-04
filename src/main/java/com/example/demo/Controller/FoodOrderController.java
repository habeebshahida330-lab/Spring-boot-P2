package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Service.FoodOrderService;

@RestController
@RequestMapping("/api/food-orders")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    // Add Order
    @PostMapping
    public FoodOrderEntity addOrder(@Valid @RequestBody FoodOrderEntity order) {
        return service.addOrder(order);
    }

    // Get All Orders
    @GetMapping
    public List<FoodOrderEntity> getAllOrders() {
        return service.getAllOrders();
    }

    // Get Order By ID
    @GetMapping("/{id}")
    public FoodOrderEntity getOrderById(@PathVariable int id) {
        return service.getOrderById(id);
    }

    // Update Order
    @PutMapping("/{id}")
    public FoodOrderEntity updateOrder(
            @PathVariable int id,
            @Valid @RequestBody FoodOrderEntity order) {

        return service.updateOrder(id, order);
    }

    // Delete Order
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable int id) {
        return service.deleteOrder(id);
    }

    // Search By Customer
    @GetMapping("/customer/{customerName}")
    public List<FoodOrderEntity> getByCustomer(
            @PathVariable String customerName) {

        return service.getByCustomer(customerName);
    }

    // Search By Status
    @GetMapping("/status/{status}")
    public List<FoodOrderEntity> getByStatus(
            @PathVariable String status) {

        return service.getByStatus(status);
    }

    // Update Order Status
    @PatchMapping("/{id}/status")
    public FoodOrderEntity updateStatus(
            @PathVariable int id,
            @RequestParam String status) {

        return service.updateStatus(id, status.toUpperCase());
    }
}