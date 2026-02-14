package com.main.mapper;

import com.main.dto.AppointmentDTO;
import com.main.entities.Appointment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    Appointment toEntity(AppointmentDTO dto);

    AppointmentDTO toDTO(Appointment entity);
}
