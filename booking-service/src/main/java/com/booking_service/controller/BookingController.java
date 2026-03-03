package com.booking_service.controller;

import com.booking_service.client.Doctor_Client;
import com.booking_service.client.Patient_Client;
import com.booking_service.dto.AppointmentDateDTO;
import com.booking_service.dto.DoctorRequestDTO;
import com.booking_service.dto.PatientDTO;
import com.booking_service.dto.TimeSlotDTO;
import com.booking_service.entity.BookingConfirmation;
import com.booking_service.repository.BookingConfirmationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {
    @Autowired
    private Doctor_Client doctorClient;
    @Autowired
    private BookingConfirmationRepository bookingConfirmationRepository;
    @Autowired
    Patient_Client patientClient;
//    http://localhost:8083/api/v1/booking/getDocById?id=1
    @GetMapping("/getDocById")
    private DoctorRequestDTO getDocById(@RequestParam Long id)
    {
        DoctorRequestDTO doctorById = doctorClient.getDoctorById(id);
        return doctorById;
    }

    @GetMapping("/getPatientById")
    private PatientDTO getPatientById(@RequestParam Long id)
    {
        PatientDTO patientDTO = patientClient.getPationId(id);
        return patientDTO;
    }
//    http://localhost:8083/api/v1/booking/book?doctorId=1&patientId=1&date=...&time=..&amount=..&ClinicName
    @PostMapping("/book")
    public String bookingCreate(@RequestParam Long doctorId, @RequestParam Long patientId,
                                @RequestParam LocalDate date, @RequestParam LocalTime time,
                                @RequestParam long amount,@RequestParam String ClinicName)
    {

        DoctorRequestDTO doctor=doctorClient.getDoctorById(doctorId);
        PatientDTO patient=patientClient.getPationId(patientId);
        BookingConfirmation booking=new BookingConfirmation();
        booking.setDoctorName(doctor.getName());
        booking.setPatientName(patient.getName());
        booking.setAddress(doctor.getAddress());
        booking.setAmount(amount);
        booking.setClinicName(ClinicName);
        for (AppointmentDateDTO appointmentDate : doctor.getAppointmentDates())
        {
            if (appointmentDate.getDate().isEqual(date))
            {
                for (TimeSlotDTO timeSlot : appointmentDate.getTimeSlots()) {
                    if (timeSlot.getTime().equals(time))
                    {
                        booking.setTime(time);
                        booking.setDate(date);
                    }
                }

            }
        }
        Optional<BookingConfirmation> existingBooking =
                bookingConfirmationRepository.findByDoctorNameAndPatientNameAndDateAndTime(
                        doctor.getName(), patient.getName(), date, time);

        if (existingBooking.isPresent()) {
            return "Duplicate booking not allowed";
        } else {
            BookingConfirmation saveBookingConfirmation =bookingConfirmationRepository.save(booking);
            return String.valueOf( saveBookingConfirmation.getId());
        }


    }

    @GetMapping("/getBookingById")
    private BookingConfirmation getBookiById(@RequestParam long id)
    {
        BookingConfirmation bookingConfirmation = bookingConfirmationRepository.findById(id).get();
    return bookingConfirmation;
    }

    @PutMapping("/payment-status")
    private String getPaymentUpdate(@RequestParam long bookingID)
    {
        BookingConfirmation bookingConfirmation = bookingConfirmationRepository.findById(bookingID).get();
        bookingConfirmation.setStatus(true);
        bookingConfirmationRepository.save(bookingConfirmation);
        return "Booking and Payment Completed";

    }
}
