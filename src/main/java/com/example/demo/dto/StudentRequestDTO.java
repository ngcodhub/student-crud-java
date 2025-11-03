package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * StudentRequestDTO (Data Transfer Object)
 * 
 * This class is used to receive data from client (frontend/API calls)
 * when creating or updating a student.
 * 
 * Why use DTOs?
 * 1. Security - Hide internal entity structure from external clients
 * 2. Flexibility - API can have different structure than database entity
 * 3. Validation - Can have different validation rules for API input
 * 4. Versioning - Can maintain different API versions easily
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDTO {

    /**
     * Note: We don't include 'id' field here because:
     * - For CREATE operations: ID is auto-generated
     * - For UPDATE operations: ID comes from URL path parameter
     */

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 100, message = "Age cannot exceed 100")
    private Integer age;

    @NotBlank(message = "Course is required")
    @Size(min = 2, max = 100, message = "Course name must be between 2 and 100 characters")
    private String course;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;

    // isActive field can be included if you want to allow clients to set active status
    private Boolean isActive = true;
}
