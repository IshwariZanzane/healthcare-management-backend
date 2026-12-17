package com.example.healthcare.service;

import com.example.healthcare.dto.PatientRequestDTO;
import com.example.healthcare.dto.PatientResponseDTO;
import com.example.healthcare.entity.Patient;
import com.example.healthcare.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository){
        this.patientRepository=patientRepository;
    }

    @Override
    public List<PatientResponseDTO> getAllPatients(){
        List<Patient> patients=patientRepository.findByIsDeletedFalse();
        return patients.stream().map(this::toDTO).toList();
    }

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO request){

        Patient patient=new Patient();
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setMobileNo(request.getMobileNo());
        patient.setAddress(request.getAddress());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setBirthDate(request.getBirthDate());
        patient.setGender(request.getGender());
        return toDTO(patientRepository.save(patient));

    }

    @Override
    public PatientResponseDTO updatePatient(long patientId, PatientRequestDTO request){
        Patient existingPatient = patientRepository.findByPatientIdAndIsDeletedFalse(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient doesn't exist."));
        existingPatient.setName(request.getName());
        existingPatient.setEmail(request.getEmail());
        existingPatient.setMobileNo(request.getMobileNo());
        existingPatient.setAddress(request.getAddress());
        existingPatient.setBloodGroup(request.getBloodGroup());
        existingPatient.setBirthDate(request.getBirthDate());
        existingPatient.setGender(request.getGender());
        return toDTO(patientRepository.save(existingPatient));
    }

    @Override
    public void deletePatient(long patientId){
        Patient patient=patientRepository.findByPatientIdAndIsDeletedFalse(patientId).
                orElseThrow(()->new IllegalArgumentException("Patient doesn't  exist"));
        patient.setDeleted(true);
        patientRepository.save(patient);
    }

    @Override
    public PatientResponseDTO getPatientById(long patientId){
        Patient patient=patientRepository.findByPatientIdAndIsDeletedFalse(patientId)
                .orElseThrow(()->new IllegalArgumentException("Patient doesn't exist."));

        return toDTO(patient);


    }
    private PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO response = new PatientResponseDTO();
        response.setPatientId(patient.getPatientId());
        response.setName(patient.getName());
        response.setEmail(patient.getEmail());
        response.setMobileNo(patient.getMobileNo());
        response.setAddress(patient.getAddress());
        response.setBloodGroup(patient.getBloodGroup());
        response.setBirthDate(patient.getBirthDate());
        response.setGender(patient.getGender());
        response.setCreatedAt(patient.getCreatedAt());
        response.setUpdatedAt(patient.getUpdatedAt());
        response.setDeleted(patient.isDeleted());
        return response;
    }

}