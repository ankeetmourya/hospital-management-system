package com.main.controller;

import com.main.dto.DiseaseDTO;
import com.main.service.DiseaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diseases")
@RequiredArgsConstructor
public class DiseaseController {

    private final DiseaseService service;

    @PostMapping
    public DiseaseDTO create(@RequestBody DiseaseDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public DiseaseDTO get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<DiseaseDTO> getByPatient(@PathVariable Long patientId) {
        return service.getByPatient(patientId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Data deleted successfully";
    }

}

