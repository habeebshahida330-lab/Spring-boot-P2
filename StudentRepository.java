
package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.StudentEntity;

public interface StudentRepository
        extends JpaRepository<StudentEntity, Integer> {

    List<StudentEntity> findByDepartment(String department);

    List<StudentEntity> findByFeeStatus(String feeStatus);
}
