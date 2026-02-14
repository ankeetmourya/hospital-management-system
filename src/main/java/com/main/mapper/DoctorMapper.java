package com.main.mapper;

import com.main.dto.DoctorDTO;
import com.main.entities.Doctor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = AppointmentMapper.class)
public interface DoctorMapper {

    Doctor toEntity(DoctorDTO dto);

    DoctorDTO toDTO(Doctor entity);
}

