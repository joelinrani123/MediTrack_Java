package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.entity.Appointment;
import com.example.hospitalManagementSystem.entity.Doctor;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.AppointmentRepository;
import com.example.hospitalManagementSystem.repository.DoctorRepository;
import com.example.hospitalManagementSystem.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public Appointment bookAppointment(Long patientId, Long doctorId, Appointment appointment){
        Patient patient = patientRepository.findById(patientId).orElse(null);
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        appointment.setAppointmentDate(appointment.getAppointmentDate());
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus("Booked");
        return appointmentRepository.save(appointment);
    }
    public List<Appointment> getAllAppointments(){
        return appointmentRepository.findAll();
    }
}
