package com.example.CleanSweep1.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("userRole")
    public String userRole(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return "";
        }
        if (session.getAttribute("customerId") != null) {
            return "customer";
        }
        if (session.getAttribute("cleanerId") != null) {
            return "cleaner";
        }
        return "";
    }

    @ModelAttribute("signedIn")
    public boolean signedIn(HttpServletRequest request) {
        return !userRole(request).isEmpty();
    }
}
