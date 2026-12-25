package com.example.healthcare.service;

import com.example.healthcare.dto.AppointmentRequestDTO;
import com.example.healthcare.dto.AppointmentResponseDTO;
import com.example.healthcare.entity.Appointment;
import com.example.healthcare.entity.Doctor;
import com.example.healthcare.entity.Patient;
import com.example.healthcare.repository.AppointmentRepository;
import com.example.healthcare.repository.DoctorLeaveDateRepository;
import com.example.healthcare.repository.DoctorRepository;
import com.example.healthcare.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final DoctorLeaveDateRepository leaveDateRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository,
                                  PatientRepository patientRepository, DoctorLeaveDateRepository leaveDateRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.leaveDateRepository = leaveDateRepository;
    }

    @Override
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public AppointmentResponseDTO getAppointmentById(long appmtId) {
        Appointment appointment = appointmentRepository.findById(appmtId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment doesn't exist."));
        return toDTO(appointment);
    }

    @Transactional
    @Override
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO request) {
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new IllegalArgumentException("Patient doesn't exist."));

        if ("INACTIVE".equals(doctor.getStatus())) {
            throw new IllegalArgumentException("Doctor is no longer active.");
        }

        LocalDate appointmentDate = request.getStartTime().toLocalDate();
        if (leaveDateRepository.existsByDoctor_DoctorIdAndLeaveDate(request.getDoctorId(), appointmentDate)) {
            throw new IllegalArgumentException("Doctor is on leave on " + appointmentDate);
        }

        if (!request.getStartTime().isBefore(request.getEndTime())) {
            throw new IllegalArgumentException("Start time must be before end time.");
        }

        int token = appointmentRepository.findMaxTokenByDoctorId(request.getDoctorId()) + 1;

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setStartTime(request.getStartTime());
        appointment.setEndTime(request.getEndTime());
        appointment.setTokenNumber(token);
        appointment.setReason(request.getReason());
        appointment.setStatus(request.getStatus().name());
        return toDTO(appointmentRepository.save(appointment));
    }

    @Transactional
    @Override
    public AppointmentResponseDTO updateAppointment(long appmtId, AppointmentRequestDTO request) {
        Optional<Appointment> appointment = appointmentRepository.findById(appmtId);
        if (appointment.isPresent()) {
            Doctor doctor = doctorRepository.findById(request.getDoctorId())
                    .orElseThrow(() -> new IllegalArgumentException("Doctor doesn't exist."));
            Patient patient = patientRepository.findById(request.getPatientId())
                    .orElseThrow(() -> new IllegalArgumentException("Patient doesn't exist."));
            if (!request.getStartTime().isBefore(request.getEndTime())) {
                throw new IllegalArgumentException("Start time must be before end time.");
            }
            Appointment existingAppointment = appointment.get();
            existingAppointment.setDoctor(doctor);
            existingAppointment.setPatient(patient);
            existingAppointment.setStartTime(request.getStartTime());
            existingAppointment.setEndTime(request.getEndTime());
            existingAppointment.setReason(request.getReason());
            existingAppointment.setStatus(request.getStatus().name());
            return toDTO(appointmentRepository.save(existingAppointment));
        }
        throw new IllegalArgumentException("Appointment doesn't exist.");
    }

    @Override
    public List<AppointmentResponseDTO> getByDoctorId(long doctorId) {
        return appointmentRepository.getByDoctor_DoctorId(doctorId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<AppointmentResponseDTO> getByPatientId(long patientId) {
        return appointmentRepository.getByPatient_PatientId(patientId).stream().map(this::toDTO).toList();
    }

    @Override
    public void deleteAppointment(long appmtId) {
        if (!appointmentRepository.existsById(appmtId)) {
            throw new IllegalArgumentException("Appointment doesn't exist.");
        }
        appointmentRepository.deleteById(appmtId);
    }

    private AppointmentResponseDTO toDTO(Appointment appointment) {
        AppointmentResponseDTO response = new AppointmentResponseDTO();
        response.setAppmtId(appointment.getAppmtId());
        response.setDoctorId(appointment.getDoctor().getDoctorId());
        response.setDoctorName(appointment.getDoctor().getName());
        response.setPatientId(appointment.getPatient().getPatientId());
        response.setPatientName(appointment.getPatient().getName());
        response.setStartTime(appointment.getStartTime());
        response.setEndTime(appointment.getEndTime());
        response.setTokenNumber(appointment.getTokenNumber());
        response.setReason(appointment.getReason());
        response.setStatus(appointment.getStatus());
        return response;
    }
}
