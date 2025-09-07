package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Doctor;
import com.example.demo.Repo.DoctorRepo;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepo doctorRepo;

    public void addDoctor(Doctor doctor) {
        doctorRepo.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public void deleteDoctor(String id) {
        doctorRepo.deleteById(id);
    }

    public Doctor getDoctorById(String id) {
        Optional<Doctor> optionalDoctor = doctorRepo.findById(id);
        return optionalDoctor.orElse(null);
    }

    public void updateDoctor(String id, Doctor updatedDoctor) {
        updatedDoctor.setId(id);
        doctorRepo.save(updatedDoctor);
    }
}
