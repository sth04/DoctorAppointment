package com.booking_service.dto;



import java.time.LocalDate;
import java.util.List;

public class AppointmentDateDTO {

    private LocalDate date;
    private List<TimeSlotDTO> timeSlots;


    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<TimeSlotDTO> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlotDTO> timeSlots) {
        this.timeSlots = timeSlots;
    }
}