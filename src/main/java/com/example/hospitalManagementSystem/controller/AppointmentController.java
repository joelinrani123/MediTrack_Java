package com.example.hospitalManagementSystem.controller;

import com.example.hospitalManagementSystem.entity.Appointment;
import com.example.hospitalManagementSystem.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/book")
    public Appointment bookAppointment(@RequestParam Long patientId, @RequestParam Long DoctorId, @RequestBody Appointment appointment){
        return appointmentService.bookAppointment(patientId, DoctorId, appointment);

    }
    @GetMapping
    public List<Appointment> getAllAppointments(){
        return appointmentService.getAllAppointments();
    }
}

