package com.example.CleanSweep1.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.CleanSweep1.entity.Cleaner;
import com.example.CleanSweep1.repository.CleanerRepository;


@Service
public class CleanerService {

    private final CleanerRepository cleanerRepository;

    public CleanerService(CleanerRepository cleanerRepository) {
        this.cleanerRepository = cleanerRepository;
    }

    public Cleaner create(Cleaner cleaner) {
        if (cleanerRepository.existsByEmail(cleaner.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }
        cleaner.setCleanerId(null);
        return cleanerRepository.save(cleaner);
    }

    public Cleaner getById(Long id) {
        return cleanerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cleaner not found"));
    }

    public Cleaner update(Long id, Cleaner updated) {
        Cleaner existing = getById(id); 
        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail()) &&
                cleanerRepository.existsByEmail(updated.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }
        if (updated.getPassword() != null && !updated.getPassword().isBlank()) {
            existing.setPassword(updated.getPassword());
        }
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setBusinessName(updated.getBusinessName());
        existing.setBusinessDescription(updated.getBusinessDescription());
        existing.setPhone(updated.getPhone());
        existing.setStreetAddress(updated.getStreetAddress());
        existing.setZipCode(updated.getZipCode());
        existing.setCity(updated.getCity());
        existing.setState(updated.getState());
        existing.setSpecialties(updated.getSpecialties());
        existing.setHourlyRate(updated.getHourlyRate());
        return cleanerRepository.save(existing);
    }

    public Cleaner login(String email, String password) {
        Cleaner cleaner = cleanerRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        if (cleaner.getPassword() == null || !cleaner.getPassword().equals(password)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        return cleaner;
    }
    

}