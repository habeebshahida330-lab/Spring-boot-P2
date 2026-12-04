
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.demo.DAO.EnrollmentDAO;
import com.example.demo.Model.EnrollmentEntity;

@Service
public class EnrollmentService {

    private final EnrollmentDAO dao;

    public EnrollmentService(EnrollmentDAO dao) {
        this.dao = dao;
    }

    private void validate(EnrollmentEntity enrollment) {

        if (enrollment.getStudentName() == null ||
                enrollment.getStudentName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Student name is required");
        }

        if (enrollment.getEmail() == null ||
                enrollment.getEmail().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Email is required");
        }

        if (enrollment.getCourseName() == null ||
                enrollment.getCourseName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Course name is required");
        }

        if (enrollment.getCourseFee() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Course fee must be greater than zero");
        }

        if (enrollment.getAmountPaid() < 0 ||
                enrollment.getAmountPaid() > enrollment.getCourseFee()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount paid must be between zero and course fee");
        }

        if (enrollment.getEnrollmentStatus() == null ||
                enrollment.getEnrollmentStatus().isBlank()) {
            enrollment.setEnrollmentStatus("ACTIVE");
        }
    }

    public EnrollmentEntity addEnrollment(EnrollmentEntity enrollment) {
        validate(enrollment);

        if (dao.duplicateExists(
                enrollment.getEmail(), enrollment.getCourseName())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Student is already enrolled in this course");
        }

        return dao.save(enrollment);
    }

    public List<EnrollmentEntity> getAll() {
        return dao.getAll();
    }

    public EnrollmentEntity getById(int id) {
        return dao.getById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Enrollment not found"));
    }

    public EnrollmentEntity update(int id, EnrollmentEntity enrollment) {
        EnrollmentEntity existing = getById(id);

        validate(enrollment);

        if (dao.duplicateExistsForOtherId(
                enrollment.getEmail(), enrollment.getCourseName(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Student is already enrolled in this course");
        }

        existing.setStudentName(enrollment.getStudentName());
        existing.setEmail(enrollment.getEmail());
        existing.setCourseName(enrollment.getCourseName());
        existing.setTrainerName(enrollment.getTrainerName());
        existing.setCourseFee(enrollment.getCourseFee());
        existing.setAmountPaid(enrollment.getAmountPaid());
        existing.setEnrollmentDate(enrollment.getEnrollmentDate());
        existing.setEnrollmentStatus(enrollment.getEnrollmentStatus());

        return dao.save(existing);
    }

    public void delete(int id) {
        getById(id);
        dao.delete(id);
    }

    public List<EnrollmentEntity> getByCourse(String courseName) {
        return dao.getByCourse(courseName);
    }

    public List<EnrollmentEntity> getByEmail(String email) {
        return dao.getByEmail(email);
    }

    public List<EnrollmentEntity> getByStatus(String status) {
        return dao.getByStatus(status);
    }

    public List<EnrollmentEntity> getPendingFees() {
        return dao.getAll().stream()
                .filter(e -> e.getPendingFees() > 0)
                .toList();
    }
}
