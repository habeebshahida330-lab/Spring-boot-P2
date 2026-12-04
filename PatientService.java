package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Model.PatientEntity;


@Service 
public class PatientService {
    private final PatientDAO dao;

    public PatientService(PatientDAO dao){
         this.dao=dao;
    }

    //Add patient
     
    public PatientEntity addPatient(PatientEntity patient) {
        return dao.savePatient(patient);
    }

    // Get all patients
    public List<PatientEntity> getAllPatient() {
        return dao.getAllPatient();
    }

    // Get patient  by ID
    public PatientEntity getPatientById(int id) {
        return dao.getPatientById(id);
    }

    // Delete  patient
    public void deleteById(int id) {
        dao.deleteById(id);
    }

    // Update  patient
    public PatientEntity updatePatient(int id, PatientEntity  patient) {
        return dao.updatePatient(id,  patient);
    }

    // Get  patient by doctor_name
    public List<PatientEntity> getPatientByDoctor_name(String doctor_name) {
        return dao.getPatientByDoctor_name(doctor_name);
    }



    
}
