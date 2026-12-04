
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Repository.EnrollmentRepository;

@Repository
public class EnrollmentDAO {

    private final EnrollmentRepository repository;

    public EnrollmentDAO(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public EnrollmentEntity save(EnrollmentEntity enrollment) {
        return repository.save(enrollment);
    }

    public List<EnrollmentEntity> getAll() {
        return repository.findAll();
    }

    public Optional<EnrollmentEntity> getById(int id) {
        return repository.findById(id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }

    public List<EnrollmentEntity> getByCourse(String courseName) {
        return repository.findByCourseNameContainingIgnoreCase(courseName);
    }

    public List<EnrollmentEntity> getByEmail(String email) {
        return repository.findByEmailIgnoreCase(email);
    }

    public List<EnrollmentEntity> getByStatus(String status) {
        return repository.findByEnrollmentStatusIgnoreCase(status);
    }

    public boolean duplicateExists(String email, String courseName) {
        return repository.existsByEmailIgnoreCaseAndCourseNameIgnoreCase(
                email, courseName);
    }

    public boolean duplicateExistsForOtherId(
            String email, String courseName, int id) {
        return repository.existsByEmailIgnoreCaseAndCourseNameIgnoreCaseAndIdNot(
                email, courseName, id);
    }
}
