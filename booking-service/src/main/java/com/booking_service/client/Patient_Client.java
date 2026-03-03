package com.booking_service.client;

import com.booking_service.dto.PatientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "pation-service")
public interface Patient_Client {
    @GetMapping("/api/v1/patient/getPatientById")
    public PatientDTO getPationId(@RequestParam("id") Long id);
}
