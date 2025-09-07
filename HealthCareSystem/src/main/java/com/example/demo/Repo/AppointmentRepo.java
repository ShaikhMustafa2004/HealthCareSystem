package com.example.demo.Repo;

import com.example.demo.Entity.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AppointmentRepo extends MongoRepository<Appointment, String> {
    Appointment findByPatientEmail(String email);
}
