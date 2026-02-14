package com.main.service;

import com.main.dto.AppointmentDTO;
import com.main.entities.Appointment;
import com.main.entities.Doctor;
import com.main.entities.Patient;
import com.main.mapper.AppointmentMapper;
import com.main.repository.AppointmentRepository;
import com.main.repository.DoctorRepository;
import com.main.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentMapper mapper;

    public AppointmentDTO create(AppointmentDTO dto) {

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Appointment appointment = mapper.toEntity(dto);
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        Appointment saved = appointmentRepository.save(appointment);

        return mapper.toDTO(saved);
    }

    public AppointmentDTO get(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        return mapper.toDTO(appointment);
    }

    public List<AppointmentDTO> getByDoctor(Long doctorId) {

        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public List<AppointmentDTO> getByPatient(Long patientId) {

        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public void delete(Long id) {

        appointmentRepository.deleteById(id);
    }
}

