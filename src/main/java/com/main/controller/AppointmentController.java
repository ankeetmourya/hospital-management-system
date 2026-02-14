package com.main.controller;

import com.main.dto.AppointmentDTO;
import com.main.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping
    public AppointmentDTO create(@RequestBody AppointmentDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public AppointmentDTO get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentDTO> getByDoctor(@PathVariable Long doctorId) {
        return service.getByDoctor(doctorId);
    }

    @GetMapping("/patient/{patientId}")
    public List<AppointmentDTO> getByPatient(@PathVariable Long patientId) {
        return service.getByPatient(patientId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
