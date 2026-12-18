package com.example.healthcare.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PatientResponseDTO{

    private long patientId;
    private String name;
    private String email;
    private String mobileNo;
    private String address;
    private String bloodGroup;
    private LocalDate birthDate;
    private String gender;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean isDeleted;
    private int age;

    public long getPatientId(){
        return patientId;
    }
    public  void setPatientId(long patientId){
        this.patientId=patientId;
    }
    public String getName(){
        return name;
    }
    public  void setName(String name){
        this.name=name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getMobileNo(){
        return mobileNo;
    }
    public void setMobileNo(String mobileNo){
        this.mobileNo=mobileNo;
    }
    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address=address;
    }
    public String getBloodGroup(){
        return bloodGroup;
    }
    public void setBloodGroup(String bloodGroup){
        this.bloodGroup=bloodGroup;
    }
    public LocalDate getBirthDate(){
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate){
        this.birthDate=birthDate;
    }
    public String getGender(){
        return gender;
    }
    public void setGender(String gender){
        this.gender=gender;
    }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public boolean isDeleted(){return isDeleted;}
    public void setDeleted(boolean deleted){isDeleted=deleted;}
    public int getAge(){return age;}
    public void setAge(int age){this.age=age;}
}