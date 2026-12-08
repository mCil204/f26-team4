package com.example.CleanSweep1.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.CleanSweep1.dto.CleanerForm;
import com.example.CleanSweep1.entity.Cleaner;
import com.example.CleanSweep1.service.CleanerService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class CleanerUiController {

    private static final String SESSION_KEY = "cleanerId";

    private final CleanerService service;

    public CleanerUiController(CleanerService service) {
        this.service = service;
    }

    @GetMapping("/cleaners/new")
    public String registerForm(Model model) {
        return showForm(model, new CleanerForm(), new HashMap<>(),
                "/cleaners", "Create Your Cleaner Profile", false);
    }

    @PostMapping("/cleaners")
    public String register(@Valid @ModelAttribute("form") CleanerForm form,
                           BindingResult result, Model model,
                           HttpSession session, RedirectAttributes ra) {
        Map<String, String> errors = fieldErrors(result);
        if (form.getPassword() == null || form.getPassword().isBlank()) {
            errors.put("password", "Password is required");
        } else if (!form.getPassword().equals(form.getConfirmPassword())) {
            errors.put("confirmPassword", "Passwords do not match");
        }
        if (!errors.isEmpty()) {
            return showForm(model, form, errors, "/cleaners", "Create Your Cleaner Profile", false);
        }
        try {
            Cleaner saved = service.create(toCleaner(form));
            session.removeAttribute("customerId");
            session.setAttribute(SESSION_KEY, saved.getCleanerId());
            ra.addFlashAttribute("message", "Welcome, " + saved.getFirstName() + "! Your cleaner profile was created.");
            return "redirect:/cleaner/profile";
        } catch (ResponseStatusException e) {
            if (e.getStatusCode().value() == HttpStatus.CONFLICT.value()) {
                errors.put("email", e.getReason());
                return showForm(model, form, errors, "/cleaners", "Create Your Cleaner Profile", false);
            }
            throw e;
        }
    }

    @PostMapping("/cleaners/login")
    public String login(@RequestParam String email, @RequestParam String password,
                        HttpSession session, Model model) {
        try {
            Cleaner cleaner = service.login(email.trim(), password);
            session.removeAttribute("customerId");
            session.setAttribute(SESSION_KEY, cleaner.getCleanerId());
            return "redirect:/cleaner/profile";
        } catch (ResponseStatusException e) {
            if (e.getStatusCode().value() == HttpStatus.UNAUTHORIZED.value()) {
                model.addAttribute("error", e.getReason());
                model.addAttribute("email", email);
                return "login";
            }
            throw e;
        }
    }

    @GetMapping("/cleaner/profile")
    public String profile(HttpSession session, Model model, RedirectAttributes ra) {
        Long id = (Long) session.getAttribute(SESSION_KEY);
        if (id == null) {
            return notSignedIn(ra);
        }
        model.addAttribute("cleaner", service.getById(id));
        return "cleaner-profile";
    }

    @GetMapping("/cleaner/profile/edit")
    public String editForm(HttpSession session, Model model, RedirectAttributes ra) {
        Long id = (Long) session.getAttribute(SESSION_KEY);
        if (id == null) {
            return notSignedIn(ra);
        }
        Cleaner c = service.getById(id);
        CleanerForm form = new CleanerForm();
        form.setFirstName(c.getFirstName());
        form.setLastName(c.getLastName());
        form.setEmail(c.getEmail());
        form.setPhone(c.getPhone());
        form.setBusinessName(c.getBusinessName());
        form.setBusinessDescription(c.getBusinessDescription());
        form.setStreetAddress(c.getStreetAddress());
        form.setCity(c.getCity());
        form.setState(c.getState());
        form.setZipCode(c.getZipCode());
        form.setSpecialties(c.getSpecialties());
        form.setHourlyRate(c.getHourlyRate());
        form.setAvailability(c.getAvailability());
        return showForm(model, form, new HashMap<>(), "/cleaner/profile/edit", "Edit Your Cleaner Profile", true);
    }

    @PostMapping("/cleaner/profile/edit")
    public String edit(@Valid @ModelAttribute("form") CleanerForm form,
                       BindingResult result, Model model,
                       HttpSession session, RedirectAttributes ra) {
        Long id = (Long) session.getAttribute(SESSION_KEY);
        if (id == null) {
            return notSignedIn(ra);
        }
        Map<String, String> errors = fieldErrors(result);
        boolean changingPassword = form.getPassword() != null && !form.getPassword().isBlank();
        if (changingPassword && !form.getPassword().equals(form.getConfirmPassword())) {
            errors.put("confirmPassword", "Passwords do not match");
        }
        if (!errors.isEmpty()) {
            return showForm(model, form, errors, "/cleaner/profile/edit", "Edit Your Cleaner Profile", true);
        }
        try {
            service.update(id, toCleaner(form));
            ra.addFlashAttribute("message", "Your profile was updated");
            return "redirect:/cleaner/profile";
        } catch (ResponseStatusException e) {
            if (e.getStatusCode().value() == HttpStatus.CONFLICT.value()) {
                errors.put("email", e.getReason());
                return showForm(model, form, errors, "/cleaner/profile/edit", "Edit Your Cleaner Profile", true);
            }
            throw e;
        }
    }

    private String showForm(Model model, CleanerForm form, Map<String, String> errors,
                            String action, String title, boolean isEdit) {
        model.addAttribute("form", form);
        model.addAttribute("errors", errors);
        model.addAttribute("formAction", action);
        model.addAttribute("formTitle", title);
        model.addAttribute("isEdit", isEdit);
        return "cleaner-form";
    }

    private Map<String, String> fieldErrors(BindingResult result) {
        Map<String, String> errors = new HashMap<>();
        result.getFieldErrors().forEach(e -> errors.putIfAbsent(e.getField(), e.getDefaultMessage()));
        return errors;
    }

    private Cleaner toCleaner(CleanerForm form) {
        Cleaner c = new Cleaner();
        c.setFirstName(form.getFirstName());
        c.setLastName(form.getLastName());
        c.setEmail(form.getEmail());
        c.setPassword(form.getPassword());
        c.setPhone(form.getPhone());
        c.setBusinessName(form.getBusinessName());
        c.setBusinessDescription(form.getBusinessDescription());
        c.setStreetAddress(form.getStreetAddress());
        c.setCity(form.getCity());
        c.setState(form.getState());
        c.setZipCode(form.getZipCode());
        c.setSpecialties(form.getSpecialties());
        c.setHourlyRate(form.getHourlyRate());
        c.setAvailability(form.getAvailability());
        return c;
    }

    private String notSignedIn(RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Please log in first.");
        return "redirect:/login";
    }

    @ExceptionHandler(ResponseStatusException.class)
    public String handleError(ResponseStatusException e, Model model, HttpServletResponse response) {
        response.setStatus(e.getStatusCode().value());
        model.addAttribute("errorMessage", e.getReason());
        return "error";
    }
}