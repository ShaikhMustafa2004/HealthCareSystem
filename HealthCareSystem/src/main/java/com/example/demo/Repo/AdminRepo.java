package com.example.demo.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.demo.Entity.Admin;

public interface AdminRepo extends MongoRepository<Admin, String> {
    Admin findByEmailAndPassword(String email, String password);
}
