package com.main.service;

import com.main.dto.DiseaseDTO;
import com.main.entities.Disease;
import com.main.entities.Patient;
import com.main.mapper.DiseaseMapper;
import com.main.repository.DiseaseRepository;
import com.main.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiseaseService {

    private final DiseaseRepository diseaseRepository;
    private final PatientRepository patientRepository;
    private final DiseaseMapper mapper;

    public DiseaseDTO create(DiseaseDTO dto) {

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Disease disease = mapper.toEntity(dto);
        disease.setPatient(patient);

        Disease saved = diseaseRepository.save(disease);

        return mapper.toDTO(saved);
    }

    public DiseaseDTO get(Long id) {

        Disease disease = diseaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disease not found"));

        return mapper.toDTO(disease);
    }

    public List<DiseaseDTO> getByPatient(Long patientId) {

        List<Disease> list = diseaseRepository.findByPatientId(patientId);

        return list.stream()
                .map(mapper::toDTO)
                .toList();
    }

    public void delete(Long id) {

        diseaseRepository.deleteById(id);
    }
}
