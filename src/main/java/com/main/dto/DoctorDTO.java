package com.main.dto;

import lombok.Data;

import java.util.List;

@Data
public class DoctorDTO {

    private Long id;
    private String name;
    private String specialization;

    private List<AppointmentDTO> appointments;
}


