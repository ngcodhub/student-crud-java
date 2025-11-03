package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Student Entity Class
 * 
 * This class represents a Student table in our database.
 * Each instance of this class corresponds to one row in the student table.
 * 
 * Annotations explained:
 * @Entity - Tells JPA this is a database entity
 * @Table - Specifies the table name in database
 * @Data - Lombok annotation that generates getters, setters, toString, equals, and hashCode methods
 * @NoArgsConstructor - Lombok generates a constructor with no parameters
 * @AllArgsConstructor - Lombok generates a constructor with all parameters
 */
@Entity
@Table(name = "students")  // This will create a table named "students" in database
@Data  // Lombok annotation - generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Generates default constructor
@AllArgsConstructor  // Generates constructor with all fields
public class Student {

    /**
     * Primary Key Field
     * 
     * @Id - Marks this field as primary key
     * @GeneratedValue - Automatically generates values for this field
     * @Column - Specifies column properties in database
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment strategy
    @Column(name = "student_id")
    private Long id;

    /**
     * Student's First Name
     * 
     * @NotBlank - Validation: field cannot be null, empty, or just whitespace
     * @Size - Validation: field length must be between 2 and 50 characters
     */
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    /**
     * Student's Last Name
     */
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    /**
     * Student's Email Address
     * 
     * @Email - Validation: must be a valid email format
     * unique = true - Ensures no two students can have same email
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    /**
     * Student's Age
     * 
     * @Min/@Max - Validation: age must be between 15 and 100
     */
    @NotNull(message = "Age is required")
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 100, message = "Age cannot exceed 100")
    @Column(name = "age", nullable = false)
    private Integer age;

    /**
     * Student's Course/Major
     */
    @NotBlank(message = "Course is required")
    @Size(min = 2, max = 100, message = "Course name must be between 2 and 100 characters")
    @Column(name = "course", nullable = false, length = 100)
    private String course;

    /**
     * Student's Phone Number
     */
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    @Column(name = "phone_number", length = 15)
    private String phoneNumber;

    /**
     * Student's Date of Birth
     */
    @Past(message = "Date of birth must be in the past")
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    /**
     * Student's Address
     */
    @Size(max = 255, message = "Address cannot exceed 255 characters")
    @Column(name = "address", length = 255)
    private String address;

    /**
     * Whether the student is currently active/enrolled
     * Default value is true (active)
     */
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    /**
     * Custom constructor for creating student with basic required fields
     * This is useful when you don't want to set all fields at once
     */
    public Student(String firstName, String lastName, String email, Integer age, String course) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.course = course;
        this.isActive = true;  // Set default value
    }

    /**
     * Helper method to get full name
     * This is a business logic method that combines first and last name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
