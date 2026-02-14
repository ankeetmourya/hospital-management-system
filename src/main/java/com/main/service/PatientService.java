package com.main.service;

import com.main.dto.PatientDTO;
import com.main.entities.Patient;
import com.main.mapper.PatientMapper;
import com.main.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repository;
    private final PatientMapper mapper;

    public PatientDTO create(PatientDTO dto){

        Patient patient = mapper.toEntity(dto);
        Patient saved = repository.save(patient);
        return mapper.toDTO(saved);

    }
    public PatientDTO get(Long id){

        Patient patient = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient Not found"));

        return mapper.toDTO(patient);
    }
}
