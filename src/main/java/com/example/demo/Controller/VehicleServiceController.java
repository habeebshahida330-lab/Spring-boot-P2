
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Service.VehicleService;

@RestController
@RequestMapping("/api/vehicle-services")
public class VehicleServiceController {

    private final VehicleService service;

    public VehicleServiceController(VehicleService service) {
        this.service = service;
    }

    // POST - Register service
    @PostMapping
    public VehicleServiceEntity addService(
            @RequestBody VehicleServiceEntity vehicleService) {

        return service.addService(vehicleService);
    }

    // GET - Get all services
    @GetMapping
    public List<VehicleServiceEntity> getAllServices() {
        return service.getAllServices();
    }

    // GET - Get service by ID
    @GetMapping("/{id}")
    public VehicleServiceEntity getServiceById(
            @PathVariable int id) {

        return service.getServiceById(id);
    }

    // PUT - Update service
    @PutMapping("/{id}")
    public VehicleServiceEntity updateService(
            @PathVariable int id,
            @RequestBody VehicleServiceEntity vehicleService) {

        return service.updateService(id, vehicleService);
    }

    // DELETE - Delete service
    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable int id) {
        return service.deleteService(id);
    }

    // GET - Search by vehicle number
    @GetMapping("/vehicle/{number}")
    public List<VehicleServiceEntity> getByVehicleNumber(
            @PathVariable String number) {

        return service.getByVehicleNumber(number);
    }

    // GET - Search by status
    @GetMapping("/status/{status}")
    public List<VehicleServiceEntity> getByStatus(
            @PathVariable String status) {

        return service.getByStatus(status);
    }

    // GET - Search by customer
    @GetMapping("/customer/{name}")
    public List<VehicleServiceEntity> getByCustomer(
            @PathVariable String name) {

        return service.getByCustomer(name);
    }

    // GET - All pending services
    @GetMapping("/pending")
    public List<VehicleServiceEntity> getPendingServices() {
        return service.getPendingServices();
    }
}
