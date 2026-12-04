
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    // Add student
    public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }

    // Get all students
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public StudentEntity getStudentById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // Delete student
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    // Update student
    public StudentEntity updateStudent(int id, StudentEntity student) {

        StudentEntity oldData = repository.findById(id).orElseThrow();

        oldData.setStudentName(student.getStudentName());
        oldData.setEmail(student.getEmail());
        oldData.setPhoneNumber(student.getPhoneNumber());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmissionDate(student.getAdmissionDate());
        oldData.setFeeStatus(student.getFeeStatus());

        return repository.save(oldData);
    }

    // Search by department
    public List<StudentEntity> getStudentByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // Search by fee status
    public List<StudentEntity> getStudentByFeeStatus(String feeStatus) {
        return repository.findByFeeStatus(feeStatus);
    }
}
