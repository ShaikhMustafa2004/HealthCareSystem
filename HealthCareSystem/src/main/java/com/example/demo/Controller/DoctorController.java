package com.example.demo.Controller;

import com.example.demo.Entity.Doctor;
import com.example.demo.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Controller
@RequestMapping("/admin/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    private static final String UPLOAD_DIR = "uploads/";

    // Show all doctors
    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "admin_manage_doctors";
    }

    // Add new doctor
    @PostMapping("/add")
    public String addDoctor(@RequestParam("name") String name,
                            @RequestParam("specialization") String specialization,
                            @RequestParam("contact") String contact,
                            @RequestParam("photo") MultipartFile file) throws IOException {

        String fileName = null;

        if (file != null && !file.isEmpty()) {
            fileName = file.getOriginalFilename();
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        }

        Doctor doctor = new Doctor(name, specialization, contact, fileName);
        doctorService.addDoctor(doctor);
        return "redirect:/admin/doctors";
    }

    // Delete doctor
    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable String id) {
        doctorService.deleteDoctor(id);
        return "redirect:/admin/doctors";
    }

    // Show edit doctor form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        model.addAttribute("doctor", doctor);
        return "edit_doctor";
    }

    // Update doctor
    @PostMapping("/update/{id}")
    public String updateDoctor(@PathVariable String id,
                               @RequestParam("name") String name,
                               @RequestParam("specialization") String specialization,
                               @RequestParam("contact") String contact,
                               @RequestParam(value = "photo", required = false) MultipartFile file) throws IOException {

        Doctor existing = doctorService.getDoctorById(id);
        if (existing == null) {
            return "redirect:/admin/doctors"; // or a 404 error page
        }

        String fileName = existing.getPhoto(); // keep existing by default

        if (file != null && !file.isEmpty()) {
            fileName = file.getOriginalFilename();
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        }

        Doctor updatedDoctor = new Doctor(name, specialization, contact, fileName);
        updatedDoctor.setId(id);
        doctorService.updateDoctor(id, updatedDoctor);

        return "redirect:/admin/doctors";
    }
}
