package com.booking_service.dto;



import java.util.List;

public class DoctorRequestDTO {

    private String name;
    private String specialization;
    private String qualification;
    private String contact;
    private String experience;
    private String url;
    private String address;

    // Instead of IDs → we take names
    private String stateName;
    private String cityName;
    private String areaName;

    private List<AppointmentDateDTO> appointment_dates;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public List<AppointmentDateDTO> getAppointmentDates() {
        return appointment_dates;
    }

    public void setAppointmentDates(List<AppointmentDateDTO> appointmentDates) {
        this.appointment_dates = appointmentDates;
    }
}
