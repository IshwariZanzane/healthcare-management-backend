package com.example.healthcare.repository;

import com.example.healthcare.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByDepartmentIgnoreCase(String department);

    List<Doctor> findByStatus(String status);

    List<Doctor> findByNameContainingIgnoreCase(String name);
}
