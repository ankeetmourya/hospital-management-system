package com.main.service;

import com.main.dto.DoctorDTO;
import com.main.entities.Doctor;
import com.main.mapper.DoctorMapper;
import com.main.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository repository;
    private final DoctorMapper mapper;

    public DoctorDTO create(DoctorDTO dto) {

        Doctor doctor = mapper.toEntity(dto);
        Doctor saved = repository.save(doctor);

        return mapper.toDTO(saved);
    }

    public DoctorDTO get(Long id) {

        Doctor doctor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return mapper.toDTO(doctor);
    }
}
