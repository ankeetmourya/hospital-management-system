package com.main.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AppointmentDTO {

    private Long id;
    private LocalDate appointmentDate;
    private Long doctorId;
    private Long patientId;
}
