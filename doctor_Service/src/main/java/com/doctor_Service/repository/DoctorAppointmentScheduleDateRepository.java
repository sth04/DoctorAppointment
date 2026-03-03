package com.doctor_Service.repository;

import com.doctor_Service.entity.DoctorAppointmentScheduleDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface DoctorAppointmentScheduleDateRepository extends JpaRepository<DoctorAppointmentScheduleDate, Long> {
}