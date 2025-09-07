package com.example.demo.Controller;

import com.example.demo.Entity.Appointment;
import com.example.demo.Entity.Doctor;
import com.example.demo.Service.AppointmentService;
import com.example.demo.Service.DoctorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;

    // Show all doctors initially (doctor search page)
    @GetMapping("/book")
    public String showFindDoctorForm(Model model) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        model.addAttribute("doctors", doctors);
        return "find_doctor";
    }

    // Filter doctors by specialization
    @PostMapping("/search")
    public String searchDoctors(@RequestParam("specialty") String specialty, Model model) {
        List<Doctor> allDoctors = doctorService.getAllDoctors();
        List<Doctor> filteredDoctors = allDoctors.stream()
                .filter(doc -> doc.getSpecialization().equalsIgnoreCase(specialty))
                .toList();
        model.addAttribute("doctors", filteredDoctors);
        return "find_doctor";
    }

    // Show booking form for selected doctor with time slots
    @GetMapping("/book/{id}")
    public String showBookingForm(@PathVariable("id") String id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor == null) {
            model.addAttribute("error", "Doctor not found.");
            return "find_doctor";
        }

        Appointment appointment = new Appointment();
        appointment.setDoctorName(doctor.getName());

        // Define 30-min time slots from 9:00 AM to 8:00 PM
        List<String> timeSlots = Arrays.asList(
            "09:00 AM","09:30 AM","10:00 AM","10:30 AM","11:00 AM","11:30 AM",
            "12:00 PM","12:30 PM","01:00 PM","01:30 PM","02:00 PM","02:30 PM",
            "03:00 PM","03:30 PM","04:00 PM","04:30 PM","05:00 PM","05:30 PM",
            "06:00 PM","06:30 PM","07:00 PM","07:30 PM","08:00 PM"
        );

        model.addAttribute("doctor", doctor);
        model.addAttribute("appointment", appointment);
        model.addAttribute("timeSlots", timeSlots);

        return "book_appointment";
    }

    // Handle booking submission
    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute Appointment appointment, Model model) {
        appointmentService.bookAppointment(appointment);
        model.addAttribute("appointment", appointment);
        return "appointment_success"; // Send directly to success page with appointment info
    }

    // Booking success page (only if redirected here, not used now)
    @GetMapping("/success")
    public String bookingSuccess(@ModelAttribute("appointment") Appointment appointment, Model model) {
        model.addAttribute("appointment", appointment);
        return "appointment_success";
    }

    // Admin view: list all appointments grouped by date and day
    @GetMapping("/list")
    public String viewAllAppointments(Model model) {
        List<Appointment> allAppointments = appointmentService.getAllAppointments();

        // Group by date + day of week
        Map<String, List<Appointment>> grouped = allAppointments.stream()
            .collect(Collectors.groupingBy(app -> {
                try {
                    LocalDate date = LocalDate.parse(app.getAppointmentDate());
                    String dayName = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
                    return date + " (" + dayName + ")";
                } catch (Exception e) {
                    return app.getAppointmentDate(); // fallback in case of parse error
                }
            }));

        model.addAttribute("appointmentsGrouped", grouped);
        return "view_appointments";
    }
}
