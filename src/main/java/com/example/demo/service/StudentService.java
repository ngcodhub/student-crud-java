package com.example.demo.service;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import com.example.demo.entity.Student;

import java.util.List;

/**
 * StudentService Interface
 * 
 * This interface defines the business operations for Student management.
 * Using an interface allows us to:
 * 1. Define contracts for business operations
 * 2. Enable easy testing with mock implementations
 * 3. Support multiple implementations if needed
 * 4. Follow dependency inversion principle
 * 
 * The service layer contains business logic and coordinates between
 * the controller (web layer) and repository (data layer).
 */
public interface StudentService {

    /**
     * Create a new student
     * 
     * @param studentRequestDTO - Student data from client
     * @return StudentResponseDTO - Created student data with generated ID
     * @throws RuntimeException if email already exists
     */
    StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO);

    /**
     * Get student by ID
     * 
     * @param id - Student's unique identifier
     * @return StudentResponseDTO - Student data
     * @throws RuntimeException if student not found
     */
    StudentResponseDTO getStudentById(Long id);

    /**
     * Get all students
     * 
     * @return List of all students in the system
     */
    List<StudentResponseDTO> getAllStudents();

    /**
     * Update existing student
     * 
     * @param id - Student ID to update
     * @param studentRequestDTO - Updated student data
     * @return StudentResponseDTO - Updated student data
     * @throws RuntimeException if student not found
     */
    StudentResponseDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO);

    /**
     * Delete student by ID
     * 
     * @param id - Student ID to delete
     * @throws RuntimeException if student not found
     */
    void deleteStudent(Long id);

    /**
     * Get student by email
     * 
     * @param email - Student's email address
     * @return StudentResponseDTO - Student data
     * @throws RuntimeException if student not found
     */
    StudentResponseDTO getStudentByEmail(String email);

    /**
     * Get students by course
     * 
     * @param course - Course name
     * @return List of students in the specified course
     */
    List<StudentResponseDTO> getStudentsByCourse(String course);

    /**
     * Get active students only
     * 
     * @return List of active students
     */
    List<StudentResponseDTO> getActiveStudents();

    /**
     * Get inactive students only
     * 
     * @return List of inactive students
     */
    List<StudentResponseDTO> getInactiveStudents();

    /**
     * Search students by name (first or last name)
     * 
     * @param name - Name to search for (partial match)
     * @return List of students matching the name
     */
    List<StudentResponseDTO> searchStudentsByName(String name);

    /**
     * Get students by age range
     * 
     * @param minAge - Minimum age
     * @param maxAge - Maximum age
     * @return List of students within age range
     */
    List<StudentResponseDTO> getStudentsByAgeRange(Integer minAge, Integer maxAge);

    /**
     * Activate/Deactivate student
     * 
     * @param id - Student ID
     * @param isActive - New active status
     * @return Updated student data
     */
    StudentResponseDTO updateStudentStatus(Long id, Boolean isActive);

    /**
     * Check if email exists (for validation)
     * 
     * @param email - Email to check
     * @return true if email exists, false otherwise
     */
    boolean emailExists(String email);

    /**
     * Get count of students by course
     * 
     * @param course - Course name
     * @return Number of students in the course
     */
    Long getStudentCountByCourse(String course);

    /**
     * Get total active students count
     * 
     * @return Number of active students
     */
    Long getActiveStudentCount();
}
