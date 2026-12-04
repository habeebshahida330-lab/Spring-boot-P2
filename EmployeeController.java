package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Hello message
    @GetMapping("/hello")
    public String name() {
        return "Employee Management System";
    }

    // Add employee
    @PostMapping

    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee) {
        return service.addEmployee(employee);
    }

    // Get all employees
    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return service.getAllEmployees();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public EmployeeEntity getEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    // Update employee
    @PutMapping("/{id}")
    public EmployeeEntity updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeEntity employee) {

        return service.updateEmployee(id, employee);
    }
    @GetMapping("department/{department}")
    public List<EmployeeEntity> getEmployeeByDepartment(@PathVariable String department){
        return service.getEmployeeByDepartment(department);
    }


}