package com.doctor_Service.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalTime;


@Entity
@Table(name = "timeSlots")
public class TimeSlots {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name="time")
    private LocalTime time;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointmentDate_ID")
    private DoctorAppointmentScheduleDate appointmentDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

//    public DoctorAppointmentScheduleDate getAppointmentDate() {
//        return appointmentDate;
//    }
public void getAppointmentDate() {
    this.appointmentDate=appointmentDate;
}

    public void setAppointmentDate(DoctorAppointmentScheduleDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
}
