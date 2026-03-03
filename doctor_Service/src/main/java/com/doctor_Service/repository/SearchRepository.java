package com.doctor_Service.repository;

import com.doctor_Service.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SearchRepository extends JpaRepository<Doctor,Long> {
    @Query("""
       SELECT d FROM Doctor d
       WHERE LOWER(d.specialization) = LOWER(:specialization)
       AND LOWER(d.area.name) = LOWER(:areaName)
       """)
    List<Doctor> searchDoctors(
            @Param("specialization") String specialization,
            @Param("areaName") String areaName
    );
}
