package com.example.healthcare.repository;

import com.example.healthcare.entity.DoctorLeaveDate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DoctorLeaveDateRepository extends JpaRepository<DoctorLeaveDate, Long> {

    List<DoctorLeaveDate> findByDoctor_DoctorId(long doctorId);

    boolean existsByDoctor_DoctorIdAndLeaveDate(long doctorId, LocalDate leaveDate);

    void deleteByDoctor_DoctorIdAndLeaveDate(long doctorId, LocalDate leaveDate);
}
