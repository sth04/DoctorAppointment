package com.doctor_Service.repository;

import com.doctor_Service.entity.City;
import com.doctor_Service.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface CityRepository extends JpaRepository<City, Long> {
    Optional<City> findByName(String name);
    Optional<City> findByNameAndState(String name, State state);
}