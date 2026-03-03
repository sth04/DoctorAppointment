package com.pation_Service.service;

import com.pation_Service.dto.PatientDTO;
import com.pation_Service.entity.Patient;
import com.pation_Service.repository.Patient_Repository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
    @Autowired
    Patient_Repository patientRepository;
    public void savePatient(PatientDTO dto) {
        Patient patientEntity=new Patient();
        BeanUtils.copyProperties(dto,patientEntity);

        patientRepository.save(patientEntity);


    }
}
