package com.example.healthcare.service;

import com.example.healthcare.dto.DoctorRequestDTO;
import com.example.healthcare.dto.DoctorResponseDTO;
import com.example.healthcare.entity.Doctor;
import com.example.healthcare.entity.DoctorLeaveDate;
import com.example.healthcare.entity.User;
import com.example.healthcare.repository.DoctorLeaveDateRepository;
import com.example.healthcare.repository.DoctorRepository;
import com.example.healthcare.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final DoctorLeaveDateRepository leaveDateRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository, UserRepository userRepository, DoctorLeaveDateRepository leaveDateRepository) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.leaveDateRepository = leaveDateRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorResponseDTO getDoctorById(long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
        return toDTO(doctor);
    }

    @Override
    public DoctorResponseDTO createDoctor(DoctorRequestDTO request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User doesn't exist."));
        Doctor doctor = new Doctor();
        doctor.setUser(user);
        mapRequestToDoctor(request, doctor);
        doctor.setStatus("ACTIVE");
        return toDTO(doctorRepository.save(doctor));
    }

    @Override
    @Transactional
    public DoctorResponseDTO updateDoctor(long doctorId, DoctorRequestDTO request) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
        mapRequestToDoctor(request, doctor);
        if (request.getStatus() != null) doctor.setStatus(request.getStatus());
        return toDTO(doctorRepository.save(doctor));
    }

    @Override
    @Transactional
    public void deleteDoctor(long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
        doctor.setStatus("INACTIVE");
        doctorRepository.save(doctor);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> searchDoctors(String name) {
        return doctorRepository.findByNameContainingIgnoreCase(name).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> getDoctorsByDepartment(String department) {
        return doctorRepository.findByDepartmentIgnoreCase(department).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> getDoctorsByStatus(String status) {
        return doctorRepository.findByStatus(status).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional
    public DoctorResponseDTO addLeaveDate(long doctorId, LocalDate leaveDate) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
        if (leaveDateRepository.existsByDoctor_DoctorIdAndLeaveDate(doctorId, leaveDate)) {
            throw new IllegalArgumentException("Leave date already exists.");
        }
        DoctorLeaveDate leave = new DoctorLeaveDate();
        leave.setDoctor(doctor);
        leave.setLeaveDate(leaveDate);
        leaveDateRepository.save(leave);
        doctor.setStatus("ON_LEAVE");
        doctorRepository.save(doctor);
        return toDTO(doctorRepository.findById(doctorId).get());
    }

    @Override
    @Transactional
    public DoctorResponseDTO removeLeaveDate(long doctorId, LocalDate leaveDate) {
        doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
        leaveDateRepository.deleteByDoctor_DoctorIdAndLeaveDate(doctorId, leaveDate);
        Doctor doctor = doctorRepository.findById(doctorId).get();
        if (doctor.getLeaveDates().isEmpty()) {
            doctor.setStatus("ACTIVE");
            doctorRepository.save(doctor);
        }
        return toDTO(doctor);
    }

    private void mapRequestToDoctor(DoctorRequestDTO request, Doctor doctor) {
        doctor.setName(request.getName());
        doctor.setGender(request.getGender());
        doctor.setDepartment(request.getDepartment());
        doctor.setSpeciality(request.getSpeciality());
        doctor.setEducation(request.getEducation());
        doctor.setMobileNo(request.getMobileNo());
        doctor.setLicenseNumber(request.getLicenseNumber());
        doctor.setExperience(request.getExperience());
        doctor.setConsultationFee(request.getConsultationFee());
    }

    private DoctorResponseDTO toDTO(Doctor doctor) {
        DoctorResponseDTO response = new DoctorResponseDTO();
        response.setDoctorId(doctor.getDoctorId());
        response.setUserId(doctor.getUser().getUserId());
        response.setEmail(doctor.getUser().getEmail());
        response.setName(doctor.getName());
        response.setGender(doctor.getGender());
        response.setDepartment(doctor.getDepartment());
        response.setSpeciality(doctor.getSpeciality());
        response.setEducation(doctor.getEducation());
        response.setMobileNo(doctor.getMobileNo());
        response.setLicenseNumber(doctor.getLicenseNumber());
        response.setExperience(doctor.getExperience());
        response.setConsultationFee(doctor.getConsultationFee());
        response.setStatus(doctor.getStatus());
        response.setLeaveDates(
                doctor.getLeaveDates() == null ? List.of() :
                        doctor.getLeaveDates().stream().map(DoctorLeaveDate::getLeaveDate).toList()
        );
        response.setCreatedAt(doctor.getCreatedAt());
        response.setUpdatedAt(doctor.getUpdatedAt());
        return response;
    }
}
