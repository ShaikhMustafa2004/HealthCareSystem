package com.example.demo.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.demo.Entity.Doctor;

public interface DoctorRepo extends MongoRepository<Doctor, String> {
}
