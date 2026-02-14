package com.main.mapper;

import com.main.dto.AppointmentDTO;
import com.main.entities.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(source = "doctorId", target = "doctor.id")
    @Mapping(source = "patientId", target = "patient.id")
    Appointment toEntity(AppointmentDTO dto);

    @Mapping(source = "doctor.id", target = "doctorId")
    @Mapping(source = "patient.id", target = "patientId")
    AppointmentDTO toDTO(Appointment entity);
}

