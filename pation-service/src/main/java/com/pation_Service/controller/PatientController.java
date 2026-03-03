package com.pation_Service.controller;

import com.pation_Service.dto.PatientDTO;
import com.pation_Service.entity.Patient;
import com.pation_Service.repository.Patient_Repository;
import com.pation_Service.service.PatientService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/patient")
public class PatientController {
    @Autowired
    PatientService service;
    @Autowired
    Patient_Repository patientRepository;
    @PostMapping("/create")
    public String createPatient(@RequestBody PatientDTO dto)
    {
        service.savePatient(dto);
        return "Done";
    }
    @GetMapping("/getPatientById")
    public PatientDTO getPationId(@RequestParam Long id)
    {
        Optional<Patient> byId = patientRepository.findById(id);
        PatientDTO dto= new PatientDTO();
        if (byId.isPresent())
        {
            BeanUtils.copyProperties(byId.get(),dto);
        }
return dto;
    }
}
