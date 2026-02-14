package com.main.dto;

import com.main.entities.Appointment;
import com.main.entities.Disease;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Data
public class PatientDTO {

    private Long id;
    private String name;
    private int age;

    private List<DiseaseDTO> diseases;
    private List<AppointmentDTO> appointments;
}


