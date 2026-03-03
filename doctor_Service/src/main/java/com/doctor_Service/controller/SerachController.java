package com.doctor_Service.controller;

import com.doctor_Service.dto.AppointmentDateDTO;
import com.doctor_Service.dto.DoctorRequestDTO;
import com.doctor_Service.dto.SearchDto;
import com.doctor_Service.dto.TimeSlotDTO;
import com.doctor_Service.entity.Doctor;
import com.doctor_Service.entity.DoctorAppointmentScheduleDate;
import com.doctor_Service.entity.TimeSlots;
import com.doctor_Service.repository.Doctor_Repository;
import com.doctor_Service.service.Search_Service;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class SerachController {

    @Autowired private Search_Service searchService;
    @Autowired private Doctor_Repository doctorRepository;
    @GetMapping("/serach")
    public ResponseEntity<List<SearchDto>> serachDoctors( @RequestParam String specialization,
                                                              @RequestParam String areaName)
    {
        List<SearchDto> searchDtos = searchService.searchDoctor(specialization, areaName);


        return new ResponseEntity<>(searchDtos, HttpStatusCode.valueOf(200));

    }

    // http://localhost:8081/api/v1/getdoctorbyid?id=1
    @GetMapping("/getdoctorbyid")
    public DoctorRequestDTO getDoctorById(@RequestParam long id){


        Doctor doctorEntity = doctorRepository.findById(id).get();
       DoctorRequestDTO dto=new DoctorRequestDTO();
        BeanUtils.copyProperties(doctorEntity,dto);
        List<AppointmentDateDTO> appointmentDateDTOS=new ArrayList<>();
        LocalDate today= LocalDate.now();
        LocalTime currentTime=LocalTime.now();

        for(DoctorAppointmentScheduleDate date:doctorEntity.getAppointment_dates() )
        {
            AppointmentDateDTO appointmentDateDTO=new AppointmentDateDTO();

              if (!date.getDate().isBefore(today))
              {

                  List<TimeSlotDTO> listOfTime=new ArrayList<>();
                  for (TimeSlots slot:date.getTimeSlots())
                  {

                          TimeSlotDTO dto1=new TimeSlotDTO();
                          dto1.setTime(slot.getTime());
                          listOfTime.add(dto1);

                  }
                  appointmentDateDTO.setTimeSlots(listOfTime);
                  appointmentDateDTO.setDate(date.getDate());
                  appointmentDateDTOS.add(appointmentDateDTO);
              }
              dto.setAppointmentDates(appointmentDateDTOS);

        }

        if (doctorEntity.getState() != null)
            dto.setStateName(doctorEntity.getState().getName());

        if (doctorEntity.getCity() != null)
            dto.setCityName(doctorEntity.getCity().getName());

        if (doctorEntity.getArea() != null)
            dto.setAreaName(doctorEntity.getArea().getName());
        System.out.println(dto);
        return dto;
    }
}
