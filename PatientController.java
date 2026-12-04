package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.PatientEntity;

import com.example.demo.Service.PatientService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

     // Hello message
    @GetMapping("/hello")
    public String name() {
        return "hospital Management System";
    }
    //Add Patient
    @PostMapping
    
    
        public  PatientEntity addPatient(@RequestBody PatientEntity patient ){
          return service.addPatient(patient);
         
    }

     // Get all Patient
    @GetMapping
    public List<PatientEntity> getAllPatient() {
        return service.getAllPatient();
    }

    // Get Patient by ID
    @GetMapping("/{id}")
    public PatientEntity getPatientById(@PathVariable int id) {
        return service.getPatientById(id);
    }

    // Delete Patient
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteById(id);
        return "Patient deleted successfully";
    }

    // Update Patient
    @PutMapping("/{id}")
    public PatientEntity updatePatient(
            @PathVariable int id,
            @RequestBody PatientEntity Patient) {

        return service.updatePatient(id, Patient);
    }

    // Get Patient by category
   @GetMapping("/doctor_name/{doctor_name}")
public List<PatientEntity> getPatientByDoctor_name(
        @PathVariable String doctor_name) {

    return service.getPatientByDoctor_name(doctor_name);
}



}
