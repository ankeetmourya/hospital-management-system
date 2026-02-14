package com.main.controller;
import com.main.dto.PatientDTO;
import com.main.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    public PatientDTO create(@RequestBody PatientDTO dto){
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public PatientDTO get(@PathVariable Long id){
        return  service.get(id);
    }


}
