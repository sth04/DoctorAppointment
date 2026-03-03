package com.doctor_Service.controller;

import com.doctor_Service.dto.APIResponce;
import com.doctor_Service.dto.AppointmentDateDTO;
import com.doctor_Service.dto.DoctorRequestDTO;
import com.doctor_Service.entity.Area;
import com.doctor_Service.entity.City;
import com.doctor_Service.entity.Doctor;
import com.doctor_Service.entity.State;
import com.doctor_Service.repository.*;
import com.doctor_Service.service.Doctor_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/doctor")
public class Doctor_Controller {

    @Autowired
    private StateRepository stateRepository;
    @Autowired
    private AreaRepository areaRepository;
    @Autowired
    private CityRepository cityRepository;
    @Autowired
    private Doctor_Service doctorService;
    @Autowired private Doctor_Repository doctorRepository;
    @Autowired private SearchRepository searchRepository;

//      http://localhost:8080/api/v1/doctor/states
    @PostMapping("/states")// Direct from Controller State saving
    public ResponseEntity<APIResponce<String>> saveState(@RequestBody State state) {
         stateRepository.save(state);
         APIResponce<String> responce=new APIResponce<>();
         responce.setMassage("state save !");
         responce.setData("Successfull");
         responce.setStatusCode(200);
         return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
    }
    //      http://localhost:8080/api/v1/doctor/city
    @PostMapping("/city/{stateId}")// Direct from Controller State saving
    public ResponseEntity<APIResponce<String>> savecity(@PathVariable Long stateId,
                                                        @RequestBody City city) {

        State state = stateRepository.findById(stateId)
                .orElseThrow(() -> new RuntimeException("State not found"));
        city.setState(state);
        cityRepository.save(city);
        APIResponce<String> responce=new APIResponce<>();
        responce.setMassage("City save !");
        responce.setData("Successfull");
        responce.setStatusCode(200);
        return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
    }
    @PostMapping("/area/{cityId}")
    public ResponseEntity<APIResponce<String>> createArea(@PathVariable Long cityId,
                           @RequestBody Area area) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new RuntimeException("City not found"));
        area.setCity(city);
        areaRepository.save(area);
        APIResponce<String> responce=new APIResponce<>();
        responce.setMassage("Area save !");
        responce.setData("Successfull");
        responce.setStatusCode(200);
        return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
    }


    @PostMapping("/save")
    public ResponseEntity<APIResponce<String>> saveDoctor(@RequestBody DoctorRequestDTO dto) {

        doctorService.createDoctor(dto);
        APIResponce<String> responce=new APIResponce<>();
        responce.setMassage("Doctor save !");
        responce.setData("Successfull");
        responce.setStatusCode(200);
        return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
    }


    @PostMapping("/update/date/{doctorId}")
    public ResponseEntity<APIResponce<String>> createArea(@PathVariable Long doctorId,
                                                          @RequestBody List<AppointmentDateDTO> dtoList)
    {
        Optional<Doctor> doctor = doctorRepository.findById(doctorId);

        if (doctor.isEmpty())
        {
            APIResponce<String> responce=new APIResponce<>();
            responce.setMassage("Doctor is not present");
            responce.setData("Not Exist");
            responce.setStatusCode(200);
            return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
        }

        doctorService.createAppointMentDate(doctorId,dtoList);
        APIResponce<String> responce=new APIResponce<>();
        responce.setMassage(doctor.get().getName()+" this doctor new apointment set");
        responce.setData("Done");
        responce.setStatusCode(200);
        return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
    }


    @PostMapping("/create")
    public ResponseEntity<APIResponce<String>> createDoctor(@RequestBody Doctor doctor) {

        doctorService.create_DoctorProfile(doctor);
        APIResponce<String> responce=new APIResponce<>();
        responce.setMassage("Doctor save !");
        responce.setData("Successfull");
        responce.setStatusCode(200);
        return new ResponseEntity<>(responce, HttpStatusCode.valueOf(200));
    }




}
