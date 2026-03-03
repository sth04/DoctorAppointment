package com.doctor_Service.repository;

import com.doctor_Service.entity.City;
import com.doctor_Service.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface Doctor_Repository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByName(String name);
}