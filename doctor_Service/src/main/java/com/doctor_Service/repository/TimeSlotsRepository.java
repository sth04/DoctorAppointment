package com.doctor_Service.repository;

import com.doctor_Service.entity.TimeSlots;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface TimeSlotsRepository extends JpaRepository<TimeSlots, Long> {
}