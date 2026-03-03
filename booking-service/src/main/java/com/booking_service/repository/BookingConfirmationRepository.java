package com.booking_service.repository;


import com.booking_service.entity.BookingConfirmation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

public interface BookingConfirmationRepository extends JpaRepository<BookingConfirmation, Long> {
    Optional<BookingConfirmation> findByDoctorNameAndPatientNameAndDateAndTime(
            String doctorName, String patientName, LocalDate date, LocalTime time);

}