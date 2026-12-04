
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    // Add enrollment
    @PostMapping
    public EnrollmentEntity addEnrollment(
            @RequestBody EnrollmentEntity enrollment) {
        return service.addEnrollment(enrollment);
    }

    // Get all enrollments
    @GetMapping
    public List<EnrollmentEntity> getAll() {
        return service.getAll();
    }

    // Get enrollment by ID
    @GetMapping("/{id}")
    public EnrollmentEntity getById(@PathVariable int id) {
        return service.getById(id);
    }

    // Update enrollment
    @PutMapping("/{id}")
    public EnrollmentEntity update(
            @PathVariable int id,
            @RequestBody EnrollmentEntity enrollment) {
        return service.update(id, enrollment);
    }

    // Delete enrollment
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Enrollment deleted successfully";
    }

    // Search by course
    @GetMapping("/course/{courseName}")
    public List<EnrollmentEntity> getByCourse(
            @PathVariable String courseName) {
        return service.getByCourse(courseName);
    }

    // Search by student email
    @GetMapping("/student/{email}")
    public List<EnrollmentEntity> getByEmail(
            @PathVariable String email) {
        return service.getByEmail(email);
    }

    // Search by status
    @GetMapping("/status/{status}")
    public List<EnrollmentEntity> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    // Get enrollments with pending fees
    @GetMapping("/pending-fees")
    public List<EnrollmentEntity> getPendingFees() {
        return service.getPendingFees();
    }
}
