package com.doctor_Service.service;

import com.doctor_Service.dto.AppointmentDateDTO;
import com.doctor_Service.dto.DoctorRequestDTO;
import com.doctor_Service.entity.*;
import com.doctor_Service.repository.AreaRepository;
import com.doctor_Service.repository.CityRepository;
import com.doctor_Service.repository.Doctor_Repository;
import com.doctor_Service.repository.StateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class Doctor_Service {

    @Autowired
    private Doctor_Repository doctorRepository;
    @Autowired private StateRepository stateRepository;
    @Autowired private CityRepository cityRepository;
    @Autowired private AreaRepository areaRepository;

    public void createDoctor(DoctorRequestDTO dto)
    {

        State state= stateRepository.findByName(dto.getStateName())
                                    .orElseThrow(() -> new RuntimeException("State not found"));
        City city= cityRepository.findByName(dto.getCityName())
                .orElseThrow(() -> new RuntimeException("City not found"));
        Area area= areaRepository.findByName(dto.getAreaName())
                .orElseThrow(() -> new RuntimeException("Area not found"));

        // 2️⃣ Convert Doctor DTO → Entity
        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setQualification(dto.getQualification());
        doctor.setContact(dto.getContact());
        doctor.setExperience(dto.getExperience());
        doctor.setUrl(dto.getUrl());
        doctor.setAddress(dto.getAddress());

        doctor.setState(state);
        doctor.setCity(city);
        doctor.setArea(area);
// 3️⃣ Convert Appointment Dates
        if (dto.getAppointmentDates() != null) {
            List<DoctorAppointmentScheduleDate> AppDates = dto.getAppointmentDates().stream().map(dateDTO -> {

                DoctorAppointmentScheduleDate dates = new DoctorAppointmentScheduleDate();
                dates.setDate(dateDTO.getDate());
                dates.setDoctors(doctor);
                if (dateDTO.getTimeSlots() != null) {
                    List<TimeSlots> slots = dateDTO.getTimeSlots().stream().map(slotDto -> {
                        TimeSlots slot = new TimeSlots();
                        slot.setTime(slotDto.getTime());
                        slot.setAppointmentDate(dates);
                        return slot;
                    }).toList();
                    dates.setTimeSlots(slots);
                }
                 return dates;
            }).toList();
            doctor.setAppointment_dates(AppDates);
        }
        doctorRepository.save(doctor);
        }

        public void  createAppointMentDate(Long doctorId,List<AppointmentDateDTO> dtolist)
        {
            Optional<Doctor> doctor = doctorRepository.findById(doctorId);
            Doctor dc=doctor.get();

            List<DoctorAppointmentScheduleDate> newDates = dtolist.stream().map(dtoDate ->
            {
                DoctorAppointmentScheduleDate datesEntity = new DoctorAppointmentScheduleDate();
                datesEntity.setDate(dtoDate.getDate());
                datesEntity.setDoctors(doctor.get());
                if (dtoDate.getTimeSlots() != null) {
                    List<TimeSlots> slots = dtoDate.getTimeSlots().stream().map(slotDto ->
                    {
                        TimeSlots slot = new TimeSlots();
                        slot.setTime(slotDto.getTime());
                        slot.setAppointmentDate(datesEntity);
                        return slot;
                    }).toList();
                    datesEntity.setTimeSlots(slots);
                }
                return datesEntity;
            }).toList();
            dc.getAppointment_dates().addAll(newDates);
            doctorRepository.save(dc);


        }


    public void create_DoctorProfile(Doctor doctor) {
        State state = stateRepository
                .findByName(doctor.getState().getName())
                .orElseGet(() -> stateRepository.save(doctor.getState()));

        // 2️⃣ Set state inside city BEFORE saving city
        City cityFromRequest = doctor.getCity();
        cityFromRequest.setState(state);

        City city = cityRepository
                .findByNameAndState(cityFromRequest.getName(), state)
                .orElseGet(() -> cityRepository.save(cityFromRequest));

        // 3️⃣ Set city inside area BEFORE saving area
        Area areaFromRequest = doctor.getArea();
        areaFromRequest.setCity(city);

        Area area = areaRepository
                .findByNameAndCity(areaFromRequest.getName(), city)
                .orElseGet(() -> areaRepository.save(areaFromRequest));

        doctor.setState(state);
        doctor.setCity(city);
        doctor.setArea(area);
        if(doctor.getAppointment_dates()!=null)
        {
            doctor.getAppointment_dates().forEach(date->{

                date.setDoctors(doctor);
                if (date.getTimeSlots()!=null)
                {
                    date.getTimeSlots().forEach(slot->{
                        slot.setAppointmentDate(date);
                    });
                }
            });
        }
        doctorRepository.save(doctor);


    }
}


