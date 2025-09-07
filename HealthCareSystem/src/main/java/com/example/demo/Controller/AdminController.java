package com.example.demo.Controller;

import com.example.demo.Entity.Admin;
import com.example.demo.Entity.Doctor;
import com.example.demo.Service.AdminService;
import com.example.demo.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private DoctorService doctorService;

    // Admin Login Page
    @GetMapping("/admin/login")
    public String showLoginPage() {
        return "login_admin";
    }

    // Handle Admin Login
    @PostMapping("/admin/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model) {
        Admin admin = adminService.login(email, password);
        if (admin != null) {
            model.addAttribute("admin", admin);
            return "dashboard_admin";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login_admin";
        }
    }
    @GetMapping("/admin/dashboard")
    public String showDashboard() {
        return "dashboard_admin";
    }
    // Show Manage Doctors Page
    @GetMapping("/admin/manage-doctors")
    public String showManageDoctorsPage(Model model) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        model.addAttribute("doctors", doctors);
        return "admin_manage_doctors";
    }

    // Add a New Doctor
    @PostMapping("/admin/add-doctor")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctorService.addDoctor(doctor);
        return "redirect:/admin/managedoctors";
    }

    // Delete a Doctor by ID
    @GetMapping("/admin/delete-doctor/{id}")
    public String deleteDoctor(@PathVariable String id) {
        doctorService.deleteDoctor(id);
        return "redirect:/admin/managedoctors";
    }

    // Show Edit Doctor Form
    @GetMapping("/admin/editdoctor/{id}")
    public String showEditDoctorForm(@PathVariable String id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        model.addAttribute("doctor", doctor);
        return "admin_edit_doctor";
    }

    // Handle Update Doctor Submission
    @PostMapping("/admin/updatedoctor/{id}")
    public String updateDoctor(@PathVariable String id, @ModelAttribute Doctor updatedDoctor) {
        doctorService.updateDoctor(id, updatedDoctor);
        return "redirect:/admin/managedoctors";
    }
}
