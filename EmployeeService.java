package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.EmployeeEntity;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    // Add employee
    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        return dao.saveEmployee(employee);
    }

    // Get all employees
    public List<EmployeeEntity> getAllEmployees() {
        return dao.getAllEmployees();
    }

    // Get employee by ID
    public EmployeeEntity getEmployeeById(int id) {
        return dao.getEmployeeById(id);
    }

    // Delete employee
    public void deleteEmployee(int id) {
        dao.deleteEmployee(id);
    }

    // Update employee
    public EmployeeEntity updateEmployee(int id, EmployeeEntity employee) {
        return dao.updateEmployee(id, employee);
    }
    public List<EmployeeEntity> getEmployeeByDepartment(String department){
        return dao.getEmployeeByDepartment(department);
    }
}