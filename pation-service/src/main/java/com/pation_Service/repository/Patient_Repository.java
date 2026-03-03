package com.pation_Service.repository;

import com.pation_Service.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface Patient_Repository extends JpaRepository<Patient, Long> {
}