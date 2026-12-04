
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Model.PatientEntity;

public interface PatientRepository extends JpaRepository<PatientEntity, Integer> {

    @Query("SELECT p FROM PatientEntity p WHERE p.doctor_name = :doctor_name")
    List<PatientEntity> findByDoctor_name(@Param("doctor_name") String doctor_name);

    List<PatientEntity> findByDisease(String disease);

    @Query("SELECT p FROM PatientEntity p WHERE p.patient_status = :status")
    List<PatientEntity> findByPatient_status(@Param("status") String patient_status);

    List<PatientEntity> findByAge(int age);
}
