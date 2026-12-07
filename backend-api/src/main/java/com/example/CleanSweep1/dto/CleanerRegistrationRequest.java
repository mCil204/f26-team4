package com.example.CleanSweep1.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.example.CleanSweep1.entity.Availability;
import com.example.CleanSweep1.entity.Specialties;

public record CleanerRegistrationRequest(
    @NotBlank @Size(max = 100) String firstName,
    @NotBlank @Size(max = 100) String lastName,
    @NotBlank @Email @Size(max = 200) String email,
    @NotBlank @Size(max = 700) String businessName,
    @Size(max = 200) String businessDescription,
    @NotBlank @Size(max = 100) String streetAddress,
    @NotBlank @Size(max = 100) String city,
    @NotBlank @Size(max = 100) String state,
    @NotBlank @Size(max = 20) String zipCode,
    @NotBlank @Size(max = 20) String phone,
    @NotNull double hourlyRate,
    @NotNull Availability availability,
    @NotNull Specialties specialties,
    @NotBlank @Size(max = 100) String password)    {
        
    }

