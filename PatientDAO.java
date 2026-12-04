package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Repository.PatientRepository;

@Component
public class PatientDAO {
    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository){
        this.repository=repository;
    }
    //Add Patient
    public PatientEntity savePatient(PatientEntity patient){
        return repository.save(patient);
    }
    //Get all Patient
    public List<PatientEntity> getAllPatient(){
        return  repository.findAll();
    } 

    //Get patient by Id
    public PatientEntity getPatientById(int id){
        return repository.findById(id).orElseThrow();
    }

    //Delete Patient
    public void deleteById(int id){
        repository.deleteById(id);
    }
    //update patient
    public PatientEntity updatePatient(int id, PatientEntity  patient){
        PatientEntity oldData=repository.findById(id).orElseThrow();

          oldData.setPatient_name(patient.getPatient_name());
          oldData.setAge(patient.getAge());
          oldData.setGender(patient.getGender());
          oldData.setPhone_number(patient.getPhone_number());
          oldData.setDisease(patient.getDisease());
          oldData.setDoctor_name(patient.getDoctor_name());
          oldData.setAdmission_date(patient.getAdmission_date());
          oldData.setRoom_number(patient.getRoom_number());
          oldData.setPatient_status(patient.getPatient_status());

          return repository.save(oldData);
    }
    //Get Patient by doctor
   public List<PatientEntity> getPatientByDoctor_name(String doctor_name) {
    return repository.findByDoctor_name(doctor_name);
}
    //Get Patient  by disease
    public List<PatientEntity>getPatientByDisease(String disease){
        return repository.findByDisease(disease);
    }
    //Get Patient by Status
     public List<PatientEntity> getPatientByPatient_status(String patient_status) {
    return repository.findByPatient_status(patient_status);
}
    //Get Patient by age
     public List<PatientEntity>getPatientByAge(int age){
        return repository.findByAge(age);
    }




    }

