package com.example.CleanSweep1.mvc;

import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.servlet.http.HttpSession;

final class UiSession {
    private UiSession() {

    }
    static Long requiredId(HttpSession session, String role) {
        Object id = session.getAttribute("userId");
        Object userRole = session.getAttribute("userRole");
        if (id == null || userRole == null || !role.equals(userRole)) {
            throw new IllegalStateException("User is not logged in or does not have the required role");
        }
        return userId;
    }
    
}


