package com.doctor_Service.repository;

import com.doctor_Service.entity.Area;
import com.doctor_Service.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface AreaRepository extends JpaRepository<Area, Long> {
    Optional<Area> findByName(String name);
    Optional<Area> findByNameAndCity(String name, City city);
}