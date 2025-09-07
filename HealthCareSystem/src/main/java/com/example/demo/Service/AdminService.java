package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Admin;
import com.example.demo.Repo.AdminRepo;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    public Admin login(String email, String password) {
        return adminRepo.findByEmailAndPassword(email, password);
    }
}
