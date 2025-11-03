package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * StudentResponseDTO (Data Transfer Object)
 * 
 * This class is used to send data to client (frontend/API responses)
 * when returning student information.
 * 
 * Why separate Response DTO?
 * 1. Control what data is exposed to clients
 * 2. Can include computed/derived fields (like fullName)
 * 3. Can exclude sensitive information
 * 4. Better API documentation and client understanding
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {

    /**
     * Student's unique identifier
     * This is included in responses so clients can reference the student
     */
    private Long id;

    private String firstName;
    private String lastName;
    
    /**
     * Computed field - combination of first and last name
     * This shows how DTOs can include derived/calculated fields
     */
    private String fullName;
    
    private String email;
    private Integer age;
    private String course;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String address;
    private Boolean isActive;

    /**
     * Constructor to create ResponseDTO from Entity
     * This is a common pattern to convert entities to response DTOs
     */
    public StudentResponseDTO(Long id, String firstName, String lastName, String email, 
                            Integer age, String course, String phoneNumber, 
                            LocalDate dateOfBirth, String address, Boolean isActive) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = firstName + " " + lastName;  // Compute full name
        this.email = email;
        this.age = age;
        this.course = course;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.isActive = isActive;
    }
}
