
package com.example.demo.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Repository.FoodOrderRepository;

@Repository
public class FoodOrderDAO {

    @Autowired
    FoodOrderRepository repository;

    // Insert Order
    public FoodOrderEntity save(FoodOrderEntity order) {
        return repository.save(order);
    }

    // Get All Orders
    public List<FoodOrderEntity> getAll() {
        return repository.findAll();
    }

    // Get Order By ID
    public FoodOrderEntity getById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Order
    public FoodOrderEntity update(FoodOrderEntity order) {
        return repository.save(order);
    }

    // Delete Order
    public void delete(int id) {
        repository.deleteById(id);
    }

    // Search By Customer Name
    public List<FoodOrderEntity> getByCustomer(String customerName) {
        return repository.findByCustomerNameContainingIgnoreCase(customerName);
    }

    // Search By Status
    public List<FoodOrderEntity> getByStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }
}
