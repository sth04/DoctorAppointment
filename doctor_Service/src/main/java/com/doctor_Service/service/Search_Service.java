package com.doctor_Service.service;


import com.doctor_Service.dto.SearchDto;
import com.doctor_Service.entity.Doctor;
import com.doctor_Service.entity.DoctorAppointmentScheduleDate;
import com.doctor_Service.entity.TimeSlots;
import com.doctor_Service.repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class Search_Service {
    @Autowired private SearchRepository searchRepository;
    public List<SearchDto> searchDoctor(String specialization, String area)
    {
        List<SearchDto> result = new ArrayList<>();
        List<Doctor> doctors =searchRepository.searchDoctors(specialization, area);

        LocalDate today = LocalDate.now();
        LocalTime currentTime = LocalTime.now();

        for(Doctor doctor:doctors)
        {
            List<LocalDate> validDates = new ArrayList<>();
            List<LocalTime> allTimeSlots = new ArrayList<>();
            SearchDto dto=new SearchDto();
            List<DoctorAppointmentScheduleDate> appointmentDates = doctor.getAppointment_dates();

            for (DoctorAppointmentScheduleDate date:appointmentDates)
            {

                List<TimeSlots> timeSlots = date.getTimeSlots();
                for (TimeSlots slot: timeSlots)
                {
                    if (date.getDate().isEqual(today))
                    {
                        if (slot.getTime().isAfter(currentTime))
                        {
                            allTimeSlots.add(slot.getTime());
                        }
                    }
                    if(date.getDate().isAfter(today))
                    {
                        allTimeSlots.add(slot.getTime());
                    }
                }
                if (!date.getDate().isBefore(today))
                {
                    validDates.add(date.getDate());
                }


            }
            dto.setDoctorId(doctor.getId());
            dto.setName(doctor.getName());
            dto.setArea(doctor.getArea().getName());
            dto.setCity(doctor.getCity().getName());
            dto.setQualification(doctor.getQualification());
            dto.setSpecialization(doctor.getSpecialization());
            dto.setDates(validDates);
            dto.setTimeSlots(allTimeSlots);
            dto.setImageUrl(doctor.getUrl());
            result.add(dto);
        }

//        List<Doctor> doctorList = doctors.stream().filter(doctor -> doctor.getAppointment_dates().stream()
//                .anyMatch(date -> date.getDate().isAfter(today)
//                                || (date.getDate().isEqual(today)
//                                && date.getTimeSlots() != null
//                                && date.getTimeSlots().stream().anyMatch(slot ->
//                                !slot.getTime().isBefore(currentTime))
//                        )
//                )
//        ).toList();


return result;
    }
    }

