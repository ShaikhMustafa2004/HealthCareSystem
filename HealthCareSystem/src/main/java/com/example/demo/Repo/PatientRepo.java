package com.example.demo.Repo;

import com.example.demo.Entity.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PatientRepo extends MongoRepository<Patient, String> {
    Patient findByEmail(String email);
}
