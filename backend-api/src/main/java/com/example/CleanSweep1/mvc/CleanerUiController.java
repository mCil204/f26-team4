package com.example.CleanSweep1.mvc;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.io.IOException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import com.example.CleanSweep1.service.AppointmentService;
import com.example.CleanSweep1.service.CleanerService;




import java.util.List;

@Controller
@RequestMapping ("/cleaners")
public class CleanerUiController {
    
    private final CleanerService cleanerService;
    private final AppointmentService appointmentService;

    public CleanerUiController(CleanerService cleanerService, AppointmentService appointmentService) {
        this.cleanerService = cleanerService;
        this.appointmentService = appointmentService;
    }

    @GetMapping ("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long cleanerId = UiSession.requiredId(session, "cleaner");
        addDashboardData(cleanerId, model);
        return "cleaner/dashboard";
    }

    @GetMapping("/profile")
    public String getCleanerProfile(HttpSession session, Model model) {
        Long cleanerId = UiSession.requiredId(session, "cleaner");
       
        model.addAttribute("cleaner", cleaner);
        return "cleaner/profile";
    }

    @GetMapping ("/edit-details")
    public String editCleanerDetails(HttpSession session, Model model) {
        Long cleanerId = UiSession.requiredId(session, "cleaner");
       model.addAttribute("cleaner", cleanerService.getById(cleanerId));
        return "cleaner/edit-details";
    }
    @PostMapping ("/edit-details")
    public String updateCleanerDetails(HttpSession session, @Valid Cleaner updatedCleaner) {
        Long cleanerId = UiSession.requiredId(session, "cleaner");
        cleanerService.update(cleanerId, updatedCleaner);
        return "redirect:/cleaners/profile";
    }
    @PostMapping ("/cancel-appointment/{appointmentId}")
    public String cancelAppointment(HttpSession session, @PathVariable Long appointmentId) {
        Long cleanerId = UiSession.requiredId(session, "cleaner");
        AppointmentService.delete(cleanerId);
        return "redirect:/cleaners/dashboard";
    }
    private void addDashboardData(Long cleanerId, Model model) {
        model.addAttribute("cleaner", cleaner);
        model.addAttribute("appointments", appointments);
    }

}
