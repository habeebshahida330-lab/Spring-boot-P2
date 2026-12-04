package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Repository.FoodOrderRepository;

@Service
public class FoodOrderService {

    private final FoodOrderRepository repository;

    public FoodOrderService(FoodOrderRepository repository) {
        this.repository = repository;
    }

    // Add Order
    public FoodOrderEntity addOrder(FoodOrderEntity order) {

        order.setTotalAmount(order.getQuantity() * order.getPrice());

        if (order.getOrderStatus() == null ||
            order.getOrderStatus().isBlank()) {
            order.setOrderStatus("PENDING");
        }

        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDate.now());
        }

        return repository.save(order);
    }

    // Get All Orders
    public List<FoodOrderEntity> getAllOrders() {
        return repository.findAll();
    }

    // Get Order By ID
    public FoodOrderEntity getOrderById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // Update Order
    public FoodOrderEntity updateOrder(int id, FoodOrderEntity newOrder) {

        FoodOrderEntity oldOrder = getOrderById(id);

        oldOrder.setCustomerName(newOrder.getCustomerName());
        oldOrder.setPhoneNumber(newOrder.getPhoneNumber());
        oldOrder.setFoodName(newOrder.getFoodName());
        oldOrder.setQuantity(newOrder.getQuantity());
        oldOrder.setPrice(newOrder.getPrice());

        oldOrder.setTotalAmount(
            newOrder.getQuantity() * newOrder.getPrice()
        );

        oldOrder.setOrderStatus(newOrder.getOrderStatus());

        return repository.save(oldOrder);
    }

    // Delete Order
    public String deleteOrder(int id) {

        FoodOrderEntity order = getOrderById(id);

        repository.delete(order);

        return "Order deleted successfully";
    }

    // Get Orders By Customer
    public List<FoodOrderEntity> getByCustomer(String customerName) {
        return repository.findByCustomerNameContainingIgnoreCase(customerName);
    }

    // Get Orders By Status
    public List<FoodOrderEntity> getByStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }

    // Update Order Status
    public FoodOrderEntity updateStatus(int id, String status) {

        FoodOrderEntity order = getOrderById(id);

        if (!status.equals("PENDING") &&
            !status.equals("PREPARING") &&
            !status.equals("DELIVERED") &&
            !status.equals("CANCELLED")) {

            throw new RuntimeException("Invalid order status");
        }

        order.setOrderStatus(status);

        return repository.save(order);
    }
}