
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Repository.VehicleServiceRepository;

@Repository
public class VehicleServiceDAO {

    private final VehicleServiceRepository repository;

    public VehicleServiceDAO(VehicleServiceRepository repository) {
        this.repository = repository;
    }

    // Save service
    public VehicleServiceEntity save(VehicleServiceEntity service) {
        return repository.save(service);
    }

    // Get all services
    public List<VehicleServiceEntity> findAll() {
        return repository.findAll();
    }

    // Find service by ID
    public Optional<VehicleServiceEntity> findById(int id) {
        return repository.findById(id);
    }

    // Delete service
    public void delete(VehicleServiceEntity service) {
        repository.delete(service);
    }

    // Search by vehicle number
    public List<VehicleServiceEntity> findByVehicleNumber(String number) {
        return repository.findByVehicleNumberIgnoreCase(number);
    }

    // Search by status
    public List<VehicleServiceEntity> findByStatus(String status) {
        return repository.findByServiceStatusIgnoreCase(status);
    }

    // Search by customer
    public List<VehicleServiceEntity> findByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    // Get pending services
    public List<VehicleServiceEntity> findPendingServices() {
        return repository.findByServiceStatusIgnoreCaseOrderByIdDesc(
                "PENDING");
    }
}
