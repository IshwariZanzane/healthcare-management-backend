package com.example.healthcare.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class DoctorResponseDTO {

    private long doctorId;
    private long userId;
    private String email;
    private String name;
    private String gender;
    private String department;
    private String speciality;
    private String education;
    private String mobileNo;
    private String licenseNumber;
    private int experience;
    private double consultationFee;
    private String status;
    private List<LocalDate> leaveDates;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public long getDoctorId() { return doctorId; }
    public void setDoctorId(long doctorId) { this.doctorId = doctorId; }
    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }
    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<LocalDate> getLeaveDates() { return leaveDates; }
    public void setLeaveDates(List<LocalDate> leaveDates) { this.leaveDates = leaveDates; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
