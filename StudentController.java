
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Service.StudentService;



@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Hello
    @GetMapping("/hello")
    public String name() {
        return "Hello Shahida - Student Management System";
    }

    // Add student
    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    // Get all students
    @GetMapping
    public List<StudentEntity> getStud() {
        return service.getAllStud();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public StudentEntity getById(@PathVariable int id) {
        return service.getStudById(id);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.delstudbyid(id);
        return "Student deleted successfully";
    }

    // Update student
    @PutMapping("/{id}")
    public StudentEntity updateStudent(
            @PathVariable int id,
            @RequestBody StudentEntity student) {
        return service.updateStud(id, student);
    }

    // Search by department
    @GetMapping("/department/{department}")
    public List<StudentEntity> getByDepartment(
            @PathVariable String department) {
        return service.getStudentByDepartment(department);
    }

    // Search by fee status
    @GetMapping("/feeStatus/{feeStatus}")
    public List<StudentEntity> getByFeeStatus(
            @PathVariable String feeStatus) {
        return service.getStudentByFeeStatus(feeStatus);
    }
}
