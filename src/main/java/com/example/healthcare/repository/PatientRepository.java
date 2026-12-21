package com.example.healthcare.repository;

import com.example.healthcare.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long>{

    List<Patient> findByIsDeletedFalse();

    Optional<Patient> findByPatientIdAndIsDeletedFalse(long patientId);

    boolean existsByMobileNoAndIsDeletedFalse(String mobileNo);

    @Query("SELECT p FROM Patient p WHERE p.isDeleted = false AND " +
            "(LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR p.mobileNo LIKE CONCAT('%', :query, '%'))")
    List<Patient> searchPatients(@Param("query") String query);
}