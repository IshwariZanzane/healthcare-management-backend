package com.example.healthcare.service;

import com.example.healthcare.dto.DoctorRequestDTO;
import com.example.healthcare.dto.DoctorResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface DoctorService{

    List<DoctorResponseDTO> getAllDoctors();

    DoctorResponseDTO getDoctorById(long doctorId);

    DoctorResponseDTO createDoctor(DoctorRequestDTO request);

    DoctorResponseDTO updateDoctor(long doctorId, DoctorRequestDTO request);

    void deleteDoctor(long doctorId);

    List<DoctorResponseDTO> searchDoctors(String name);

    List<DoctorResponseDTO> getDoctorsByDepartment(String department);

    List<DoctorResponseDTO> getDoctorsByStatus(String status);

    DoctorResponseDTO addLeaveDate(long doctorId, LocalDate leaveDate);

    DoctorResponseDTO removeLeaveDate(long doctorId, LocalDate leaveDate);
}