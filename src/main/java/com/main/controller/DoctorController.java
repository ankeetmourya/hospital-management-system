package com.main.controller;

import com.main.dto.DoctorDTO;
import com.main.entities.Doctor;
import com.main.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService service;

    @PostMapping
    public DoctorDTO create(@RequestBody DoctorDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public DoctorDTO get(@PathVariable Long id) {
        return service.get(id);
    }



}
