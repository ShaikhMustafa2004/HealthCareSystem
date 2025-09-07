package com.example.demo.Controller;

import com.example.demo.Entity.Appointment;
import com.example.demo.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/patient/login")
    public String showLoginForm() {
        return "patient_login";
    }

    @PostMapping("/patient/login")
    public String loginPatient(@RequestParam String email,
                               @RequestParam String password,
                               Model model) {
        Appointment appointment = patientService.login(email, password);
        if (appointment != null) {
            model.addAttribute("appointment", appointment);  // pass appointment to dashboard
            return "patient_dashboard";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "patient_login";
        }
    }
}
