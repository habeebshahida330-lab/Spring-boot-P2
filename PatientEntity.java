package com.example.demo.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class PatientEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "patient_name", nullable = false)
    private String patient_name;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
   private String phone_number;

    @Column(nullable = false)
    private String disease;

    @Column(nullable = false)
    private String doctor_name;

    @Column(nullable = false)
    private LocalDate admission_date;

    @Column(nullable = false)
    private String room_number;

     @Column(nullable = false)
     private String patient_status;

     public int getId(){
        return id;
     }
     public void setId(int id){
        this.id=id;
     }
     public String getPatient_name(){
        return patient_name;
     }
     public void setPatient_name( String patient_name){
        this.patient_name=patient_name;
     }
     public int getAge(){
        return age;
     }
     public void setAge(int age){
        this.age=age;
     }
     public String getGender(){
        return gender;
     }
     public void setGender(String gender){
        this.gender=gender;

     }
     public String getPhone_number(){
        return phone_number;
     }
     public void setPhone_number(String phone_number){
        this.phone_number=phone_number;
     }
     public String getDisease(){
        return disease;
     }
     public void setDisease(String disease){
        this.disease=disease;
     }
     public String getDoctor_name(){
        return doctor_name;
     }
     public void setDoctor_name(String doctor_name){
        this.doctor_name=doctor_name;
     }
      public LocalDate getAdmission_date(){
        return admission_date;
     }
     public void setAdmission_date(LocalDate admission_date){
        this.admission_date= admission_date;
     }

      public String getRoom_number(){
        return room_number;
     }
     public void setRoom_number(String room_number){
        this.room_number=room_number;
     }
     public String getPatient_status(){
        return patient_status;
     }
     public void setPatient_status(String patient_status){
        this.patient_status=patient_status;
     }
     

    
}
