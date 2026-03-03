package com.doctor_Service.dto;

import java.time.LocalTime;

public class TimeSlotDTO {

    private LocalTime time;

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}