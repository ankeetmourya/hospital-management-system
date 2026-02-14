package com.main.mapper;

import com.main.dto.PatientDTO;
import com.main.entities.Patient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    Patient toEntity(PatientDTO dto);

    PatientDTO toDTO(Patient entity);
}
