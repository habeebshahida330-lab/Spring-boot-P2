
package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.VehicleServiceDAO;
import com.example.demo.Model.VehicleServiceEntity;

@Service
public class VehicleService {

    private final VehicleServiceDAO dao;

    public VehicleService(VehicleServiceDAO dao) {
        this.dao = dao;
    }

    // Validate service details
    private void validate(VehicleServiceEntity service) {

        if (service.getCustomerName() == null ||
                service.getCustomerName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer name is required");
        }

        if (service.getVehicleNumber() == null ||
                service.getVehicleNumber().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Vehicle number is required");
        }

        if (service.getServiceCharge() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Service charge cannot be negative");
        }

        if (service.getServiceStatus() == null ||
                service.getServiceStatus().isBlank()) {
            service.setServiceStatus("PENDING");
        }

        String status = service.getServiceStatus().toUpperCase();

        if (!status.equals("PENDING") &&
                !status.equals("IN_PROGRESS") &&
                !status.equals("COMPLETED")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be PENDING, IN_PROGRESS or COMPLETED");
        }

        service.setServiceStatus(status);
    }

    // Add new service
    public VehicleServiceEntity addService(
            VehicleServiceEntity service) {

        validate(service);

        return dao.save(service);
    }

    // Get all services
    public List<VehicleServiceEntity> getAllServices() {
        return dao.findAll();
    }

    // Get service by ID
    public VehicleServiceEntity getServiceById(int id) {

        return dao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Service record not found"));
    }

    // Update service
    public VehicleServiceEntity updateService(
            int id, VehicleServiceEntity service) {

        VehicleServiceEntity oldService = getServiceById(id);

        service.setId(id);

        if (service.getServiceStatus() == null ||
                service.getServiceStatus().isBlank()) {
            service.setServiceStatus(oldService.getServiceStatus());
        }

        validate(service);

        return dao.save(service);
    }

    // Delete service
    public String deleteService(int id) {

        VehicleServiceEntity service = getServiceById(id);

        dao.delete(service);

        return "Service record deleted successfully";
    }

    // Search by vehicle number
    public List<VehicleServiceEntity> getByVehicleNumber(
            String number) {
        return dao.findByVehicleNumber(number);
    }

    // Search by status
    public List<VehicleServiceEntity> getByStatus(String status) {

        return dao.findByStatus(status);
    }

    // Search by customer
    public List<VehicleServiceEntity> getByCustomer(String name) {

        return dao.findByCustomer(name);
    }

    // Get all pending services
    public List<VehicleServiceEntity> getPendingServices() {

        return dao.findPendingServices();
    }
}
