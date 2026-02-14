package com.main.mapper;

import com.main.dto.DiseaseDTO;
import com.main.entities.Disease;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DiseaseMapper {

    @Mapping(source = "patient.id", target = "patientId")
    DiseaseDTO toDTO(Disease entity);

    @Mapping(source = "patientId", target = "patient.id")
    Disease toEntity(DiseaseDTO dto);
}
