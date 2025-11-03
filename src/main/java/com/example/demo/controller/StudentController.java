package com.example.demo.controller;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * StudentController - REST API Controller
 * 
 * This class handles HTTP requests and responses for student operations.
 * It acts as the entry point for all student-related API calls.
 * 
 * Annotations explained:
 * @RestController - Combines @Controller and @ResponseBody
 * @RequestMapping - Base URL path for all endpoints in this controller
 * @RequiredArgsConstructor - Lombok generates constructor for final fields
 * @Slf4j - Lombok generates logger for logging
 */
@RestController
@RequestMapping("/api/students")  // Base URL: http://localhost:8080/api/students
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    /**
     * Service layer dependency injection
     */
    private final StudentService studentService;

    // ========== CRUD OPERATIONS ==========

    /**
     * CREATE - Add new student
     * 
     * HTTP Method: POST
     * URL: POST /api/students
     * Request Body: StudentRequestDTO (JSON)
     * Response: StudentResponseDTO (JSON) with HTTP 201 Created
     * 
     * @Valid annotation triggers validation on the DTO
     */
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(
            @Valid @RequestBody StudentRequestDTO studentRequestDTO) {
        
        log.info("Received request to create student with email: {}", studentRequestDTO.getEmail());
        
        try {
            StudentResponseDTO createdStudent = studentService.createStudent(studentRequestDTO);
            log.info("Student created successfully with ID: {}", createdStudent.getId());
            
            // Return HTTP 201 Created with the created student data
            return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
            
        } catch (RuntimeException e) {
            log.error("Error creating student: {}", e.getMessage());
            throw e; // Let global exception handler deal with this
        }
    }

    /**
     * READ - Get student by ID
     * 
     * HTTP Method: GET
     * URL: GET /api/students/{id}
     * Path Variable: id (Long)
     * Response: StudentResponseDTO (JSON) with HTTP 200 OK
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        log.info("Received request to get student with ID: {}", id);
        
        try {
            StudentResponseDTO student = studentService.getStudentById(id);
            log.info("Student retrieved successfully: {}", student.getEmail());
            
            return ResponseEntity.ok(student); // HTTP 200 OK
            
        } catch (RuntimeException e) {
            log.error("Error retrieving student with ID {}: {}", id, e.getMessage());
            throw e;
        }
    }

    /**
     * READ - Get all students
     * 
     * HTTP Method: GET
     * URL: GET /api/students
     * Response: List<StudentResponseDTO> (JSON) with HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        log.info("Received request to get all students");
        
        List<StudentResponseDTO> students = studentService.getAllStudents();
        log.info("Retrieved {} students", students.size());
        
        return ResponseEntity.ok(students);
    }

    /**
     * UPDATE - Update existing student
     * 
     * HTTP Method: PUT
     * URL: PUT /api/students/{id}
     * Path Variable: id (Long)
     * Request Body: StudentRequestDTO (JSON)
     * Response: StudentResponseDTO (JSON) with HTTP 200 OK
     */
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO studentRequestDTO) {
        
        log.info("Received request to update student with ID: {}", id);
        
        try {
            StudentResponseDTO updatedStudent = studentService.updateStudent(id, studentRequestDTO);
            log.info("Student updated successfully with ID: {}", updatedStudent.getId());
            
            return ResponseEntity.ok(updatedStudent);
            
        } catch (RuntimeException e) {
            log.error("Error updating student with ID {}: {}", id, e.getMessage());
            throw e;
        }
    }

    /**
     * DELETE - Delete student by ID
     * 
     * HTTP Method: DELETE
     * URL: DELETE /api/students/{id}
     * Path Variable: id (Long)
     * Response: No content with HTTP 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        log.info("Received request to delete student with ID: {}", id);
        
        try {
            studentService.deleteStudent(id);
            log.info("Student deleted successfully with ID: {}", id);
            
            // Return HTTP 204 No Content (successful deletion, no response body)
            return ResponseEntity.noContent().build();
            
        } catch (RuntimeException e) {
            log.error("Error deleting student with ID {}: {}", id, e.getMessage());
            throw e;
        }
    }

    // ========== SEARCH OPERATIONS ==========

    /**
     * SEARCH - Get student by email
     * 
     * HTTP Method: GET
     * URL: GET /api/students/email/{email}
     * Path Variable: email (String)
     * Response: StudentResponseDTO (JSON)
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<StudentResponseDTO> getStudentByEmail(@PathVariable String email) {
        log.info("Received request to get student with email: {}", email);
        
        StudentResponseDTO student = studentService.getStudentByEmail(email);
        return ResponseEntity.ok(student);
    }

    /**
     * SEARCH - Get students by course
     * 
     * HTTP Method: GET
     * URL: GET /api/students/course/{course}
     * Path Variable: course (String)
     * Response: List<StudentResponseDTO> (JSON)
     */
    @GetMapping("/course/{course}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByCourse(@PathVariable String course) {
        log.info("Received request to get students by course: {}", course);
        
        List<StudentResponseDTO> students = studentService.getStudentsByCourse(course);
        log.info("Found {} students in course: {}", students.size(), course);
        
        return ResponseEntity.ok(students);
    }

    /**
     * SEARCH - Get active students
     * 
     * HTTP Method: GET
     * URL: GET /api/students/active
     * Response: List<StudentResponseDTO> (JSON)
     */
    @GetMapping("/active")
    public ResponseEntity<List<StudentResponseDTO>> getActiveStudents() {
        log.info("Received request to get active students");
        
        List<StudentResponseDTO> students = studentService.getActiveStudents();
        log.info("Found {} active students", students.size());
        
        return ResponseEntity.ok(students);
    }

    /**
     * SEARCH - Get inactive students
     * 
     * HTTP Method: GET
     * URL: GET /api/students/inactive
     * Response: List<StudentResponseDTO> (JSON)
     */
    @GetMapping("/inactive")
    public ResponseEntity<List<StudentResponseDTO>> getInactiveStudents() {
        log.info("Received request to get inactive students");
        
        List<StudentResponseDTO> students = studentService.getInactiveStudents();
        log.info("Found {} inactive students", students.size());
        
        return ResponseEntity.ok(students);
    }

    /**
     * SEARCH - Search students by name
     * 
     * HTTP Method: GET
     * URL: GET /api/students/search?name={name}
     * Request Parameter: name (String)
     * Response: List<StudentResponseDTO> (JSON)
     * 
     * @RequestParam gets query parameters from URL
     * Example: /api/students/search?name=John
     */
    @GetMapping("/search")
    public ResponseEntity<List<StudentResponseDTO>> searchStudentsByName(
            @RequestParam String name) {
        
        log.info("Received request to search students by name: {}", name);
        
        List<StudentResponseDTO> students = studentService.searchStudentsByName(name);
        log.info("Found {} students matching name: {}", students.size(), name);
        
        return ResponseEntity.ok(students);
    }

    /**
     * SEARCH - Get students by age range
     * 
     * HTTP Method: GET
     * URL: GET /api/students/age-range?minAge={min}&maxAge={max}
     * Request Parameters: minAge (Integer), maxAge (Integer)
     * Response: List<StudentResponseDTO> (JSON)
     * 
     * Example: /api/students/age-range?minAge=18&maxAge=25
     */
    @GetMapping("/age-range")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByAgeRange(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge) {
        
        log.info("Received request to get students by age range: {} - {}", minAge, maxAge);
        
        List<StudentResponseDTO> students = studentService.getStudentsByAgeRange(minAge, maxAge);
        log.info("Found {} students in age range {} - {}", students.size(), minAge, maxAge);
        
        return ResponseEntity.ok(students);
    }

    // ========== STATUS OPERATIONS ==========

    /**
     * UPDATE - Update student status (activate/deactivate)
     * 
     * HTTP Method: PATCH
     * URL: PATCH /api/students/{id}/status?isActive={status}
     * Path Variable: id (Long)
     * Request Parameter: isActive (Boolean)
     * Response: StudentResponseDTO (JSON)
     * 
     * PATCH is used for partial updates (updating only status field)
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<StudentResponseDTO> updateStudentStatus(
            @PathVariable Long id,
            @RequestParam Boolean isActive) {
        
        log.info("Received request to update status for student ID: {}, new status: {}", id, isActive);
        
        StudentResponseDTO updatedStudent = studentService.updateStudentStatus(id, isActive);
        log.info("Student status updated successfully for ID: {}", id);
        
        return ResponseEntity.ok(updatedStudent);
    }

    // ========== UTILITY OPERATIONS ==========

    /**
     * CHECK - Check if email exists
     * 
     * HTTP Method: GET
     * URL: GET /api/students/email-exists?email={email}
     * Request Parameter: email (String)
     * Response: Boolean (JSON)
     * 
     * This endpoint is useful for frontend validation
     */
    @GetMapping("/email-exists")
    public ResponseEntity<Boolean> emailExists(@RequestParam String email) {
        log.info("Received request to check if email exists: {}", email);
        
        boolean exists = studentService.emailExists(email);
        log.info("Email {} exists: {}", email, exists);
        
        return ResponseEntity.ok(exists);
    }

    /**
     * COUNT - Get student count by course
     * 
     * HTTP Method: GET
     * URL: GET /api/students/course/{course}/count
     * Path Variable: course (String)
     * Response: Long (JSON)
     */
    @GetMapping("/course/{course}/count")
    public ResponseEntity<Long> getStudentCountByCourse(@PathVariable String course) {
        log.info("Received request to get student count for course: {}", course);
        
        Long count = studentService.getStudentCountByCourse(course);
        log.info("Student count for course {}: {}", course, count);
        
        return ResponseEntity.ok(count);
    }

    /**
     * COUNT - Get active student count
     * 
     * HTTP Method: GET
     * URL: GET /api/students/active/count
     * Response: Long (JSON)
     */
    @GetMapping("/active/count")
    public ResponseEntity<Long> getActiveStudentCount() {
        log.info("Received request to get active student count");
        
        Long count = studentService.getActiveStudentCount();
        log.info("Active student count: {}", count);
        
        return ResponseEntity.ok(count);
    }
}
