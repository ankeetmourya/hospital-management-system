package com.main.dto;

import lombok.Data;

@Data
public class DiseaseDTO {

    private Long id;
    private String diseaseName;
    private String description;
    private Long patientId;
}

