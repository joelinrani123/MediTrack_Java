package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.entity.Doctor;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
   public final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }


    public Doctor addDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors(){
        return doctorRepository.findAll();
    }
    public Doctor getDoctorById(Long id){
        return doctorRepository.getById(id);
    }
    public Doctor updateDoctor(Long id, Doctor doctor){
        Doctor doctorFromDB = getDoctorById(id);
        doctorFromDB.setName(doctor.getName());
        doctorFromDB.setSpecialization(doctor.getSpecialization());
        return doctorRepository.save(doctorFromDB);
    }
    public void deleteDoctorById(Long id){
        doctorRepository.deleteById(id);
    }

}
