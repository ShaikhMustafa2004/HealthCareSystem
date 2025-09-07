package com.example.demo.Service;

import com.example.demo.Entity.Appointment;
import com.example.demo.Repo.AppointmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    @Autowired
    private AppointmentRepo appointmentRepo;

    public Appointment login(String email, String password) {
        Appointment appointment = appointmentRepo.findByPatientEmail(email.trim().toLowerCase());

        if (appointment != null && appointment.getPatientPassword().equals(password)) {
            return appointment;
        }
        return null;
    }
}
