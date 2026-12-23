package com.example.healthcare.entity;

import jakarta.persistence.*;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="doctors")
public class Doctor{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="doctor_id")
    private long doctorId;

    @OneToOne
    @JoinColumn(name="user_id",nullable = false)
    private User user;

    @Column(name="name",nullable = false)
    private String name;

    @Column(name="department")
    private String department;

    @Column(name="speciality")
    private String speciality;

    @Column(name="education")
    private String education;

    @Column(name="mobile_no")
    private String mobileNo;

    @Column(name="gender")
    private String gender;

    @Column(name="license_number")
    private String licenseNumber;

    @Column(name="experience")
    private int experience;

    @Column(name="consultation_fee")
    private double consultationFee;

    @Column(name="status", nullable = false)
    private String status="ACTIVE";

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<DoctorLeaveDate> leaveDates;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate(){
        createdAt=LocalDateTime.now();
        updatedAt=LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate(){
        updatedAt=LocalDateTime.now();
    }

    public long getDoctorId(){
        return doctorId;
    }
    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user=user;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getDepartment(){
        return department;
    }
    public void setDepartment(String department){
        this.department=department;
    }
    public String getSpeciality(){
        return speciality;
    }
    public void setSpeciality(String speciality){
        this.speciality=speciality;
    }
    public String getEducation(){
        return education;
    }
    public void setEducation(String education){
        this.education=education;
    }
    public String getMobileNo(){
        return mobileNo;
    }
    public void setMobileNo(String mobileNo){
        this.mobileNo=mobileNo;
    }
    public String getGender(){return gender;}
    public void setGender(String gender){this.gender=gender;}
    public String getLicenseNumber(){return licenseNumber;}
    public void setLicenseNumber(String licenseNumber){this.licenseNumber=licenseNumber;}
    public int getExperience(){return experience;}
    public void setExperience(int experience){this.experience=experience;}
    public double getConsultationFee(){return consultationFee;}
    public void setConsultationFee(double consultationFee){this.consultationFee=consultationFee;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public List<DoctorLeaveDate> getLeaveDates(){return leaveDates;}
    public void setLeaveDates(List<DoctorLeaveDate> leaveDates){this.leaveDates=leaveDates;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public LocalDateTime getUpdatedAt(){return updatedAt;}
}