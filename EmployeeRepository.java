package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.EmployeeEntity;

public interface EmployeeRepository
        extends JpaRepository<EmployeeEntity, Integer> {
      List<EmployeeEntity> findByDepartment(String department);
}