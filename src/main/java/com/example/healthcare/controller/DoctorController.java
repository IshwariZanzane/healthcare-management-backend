package com.example.healthcare.controller;

import com.example.healthcare.dto.DoctorRequestDTO;
import com.example.healthcare.dto.DoctorResponseDTO;
import com.example.healthcare.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{doctorId}")
    public DoctorResponseDTO getDoctorById(@PathVariable long doctorId) {
        return doctorService.getDoctorById(doctorId);
    }

    @GetMapping("/search")
    public List<DoctorResponseDTO> searchDoctors(@RequestParam String name) {
        return doctorService.searchDoctors(name);
    }

    @GetMapping("/department/{department}")
    public List<DoctorResponseDTO> getDoctorsByDepartment(@PathVariable String department) {
        return doctorService.getDoctorsByDepartment(department);
    }

    @GetMapping("/status/{status}")
    public List<DoctorResponseDTO> getDoctorsByStatus(@PathVariable String status) {
        return doctorService.getDoctorsByStatus(status);
    }

    @PostMapping
    public DoctorResponseDTO createDoctor(@Valid @RequestBody DoctorRequestDTO request) {
        return doctorService.createDoctor(request);
    }

    @PutMapping("/{doctorId}")
    public DoctorResponseDTO updateDoctor(@PathVariable long doctorId, @Valid @RequestBody DoctorRequestDTO request) {
        return doctorService.updateDoctor(doctorId, request);
    }

    @DeleteMapping("/{doctorId}")
    public void deleteDoctor(@PathVariable long doctorId) {
        doctorService.deleteDoctor(doctorId);
    }

    @PostMapping("/{doctorId}/leave")
    public DoctorResponseDTO addLeaveDate(@PathVariable long doctorId, @RequestParam LocalDate date) {
        return doctorService.addLeaveDate(doctorId, date);
    }

    @DeleteMapping("/{doctorId}/leave")
    public DoctorResponseDTO removeLeaveDate(@PathVariable long doctorId, @RequestParam LocalDate date) {
        return doctorService.removeLeaveDate(doctorId, date);
    }
}
