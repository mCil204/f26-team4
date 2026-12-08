package com.example.CleanSweep1.dto;

import com.example.CleanSweep1.entity.Availability;
import com.example.CleanSweep1.entity.Specialties;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CleanerForm {
     @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Size(max = 200)
    private String email;

    private String phone;

    @NotBlank(message = "Street address is required")
    private String street;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "Zip code is required")
    private String zip;

    @NotBlank(message = "Business name is required")
    private String businessName;

    @Size(max = 200)
    private String businessDescription;

    private Specialties specialties;

    private double hourlyRate;

    private Availability availability;

    @Size(max = 100)
    private String password;
    private String confirmPassword;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String v) {
        this.firstName = v;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String v) {
        this.lastName = v;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String v) {
        this.email = v;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String v) {
        this.phone = v;
    }

    public String getBusinessName(){
        return businessName;
    }

    public void setBusinessName(String v) {
        this.businessName = v;
    }

    public String getBusinessDescription() {
        return businessDescription;
    }

    public void setBusinessDescription(String v) {
        this.businessDescription = v;
    }

    public String getStreetAddress() {
        return street;
    }

    public void setStreetAddress(String v) {
        this.street = v;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String v) {
        this.city = v;
    }

    public String getState() {
        return state;
    }

    public void setState(String v) {
        this.state = v;
    }

    public String getZipCode() {
        return zip;
    }

    public void setZipCode(String v) {
        this.zip = v;
    }

    public Specialties getSpecialties() {
        return specialties;
    }

    public void setSpecialties(Specialties v) {
        this.specialties = v;
    }

    public Availability getAvailability() {
        return availability;
    }

    public void setAvailability(Availability v) {
        this.availability = v;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double v) {
        this.hourlyRate = v;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String v) {
        this.password = v;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String v) {
        this.confirmPassword = v;
    }

}
