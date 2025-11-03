package com.example.demo.controller;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import com.example.demo.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * StudentControllerTest
 * 
 * This class contains unit tests for the StudentController.
 * It tests the REST API endpoints without starting the full application.
 * 
 * @WebMvcTest - Loads only the web layer (controllers, filters, etc.)
 * @MockBean - Creates mock objects for dependencies
 */
@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc; // Used to perform HTTP requests in tests

    @MockBean
    private StudentService studentService; // Mock the service layer

    @Autowired
    private ObjectMapper objectMapper; // Converts objects to/from JSON

    private StudentRequestDTO studentRequestDTO;
    private StudentResponseDTO studentResponseDTO;

    /**
     * Setup method that runs before each test
     * Creates sample test data
     */
    @BeforeEach
    void setUp() {
        // Create sample request DTO for testing
        studentRequestDTO = new StudentRequestDTO();
        studentRequestDTO.setFirstName("John");
        studentRequestDTO.setLastName("Doe");
        studentRequestDTO.setEmail("john.doe@test.com");
        studentRequestDTO.setAge(20);
        studentRequestDTO.setCourse("Computer Science");
        studentRequestDTO.setPhoneNumber("1234567890");
        studentRequestDTO.setDateOfBirth(LocalDate.of(2003, 5, 15));
        studentRequestDTO.setAddress("Test Address");
        studentRequestDTO.setIsActive(true);

        // Create sample response DTO for testing
        studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(1L);
        studentResponseDTO.setFirstName("John");
        studentResponseDTO.setLastName("Doe");
        studentResponseDTO.setFullName("John Doe");
        studentResponseDTO.setEmail("john.doe@test.com");
        studentResponseDTO.setAge(20);
        studentResponseDTO.setCourse("Computer Science");
        studentResponseDTO.setPhoneNumber("1234567890");
        studentResponseDTO.setDateOfBirth(LocalDate.of(2003, 5, 15));
        studentResponseDTO.setAddress("Test Address");
        studentResponseDTO.setIsActive(true);
    }

    /**
     * Test CREATE operation - POST /api/students
     */
    @Test
    void testCreateStudent() throws Exception {
        // Mock service method
        when(studentService.createStudent(any(StudentRequestDTO.class)))
                .thenReturn(studentResponseDTO);

        // Perform HTTP POST request and verify response
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentRequestDTO)))
                .andExpect(status().isCreated()) // Expect HTTP 201 Created
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andExpect(jsonPath("$.email").value("john.doe@test.com"))
                .andExpect(jsonPath("$.course").value("Computer Science"));
    }

    /**
     * Test READ operation - GET /api/students/{id}
     */
    @Test
    void testGetStudentById() throws Exception {
        // Mock service method
        when(studentService.getStudentById(1L)).thenReturn(studentResponseDTO);

        // Perform HTTP GET request and verify response
        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk()) // Expect HTTP 200 OK
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.email").value("john.doe@test.com"));
    }

    /**
     * Test READ operation - GET /api/students
     */
    @Test
    void testGetAllStudents() throws Exception {
        // Create list of students for testing
        List<StudentResponseDTO> students = Arrays.asList(studentResponseDTO);

        // Mock service method
        when(studentService.getAllStudents()).thenReturn(students);

        // Perform HTTP GET request and verify response
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("John"));
    }

    /**
     * Test UPDATE operation - PUT /api/students/{id}
     */
    @Test
    void testUpdateStudent() throws Exception {
        // Mock service method
        when(studentService.updateStudent(anyLong(), any(StudentRequestDTO.class)))
                .thenReturn(studentResponseDTO);

        // Perform HTTP PUT request and verify response
        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentRequestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"));
    }

    /**
     * Test DELETE operation - DELETE /api/students/{id}
     */
    @Test
    void testDeleteStudent() throws Exception {
        // Mock service method (void method doesn't return anything)
        // No need to mock return value for void methods

        // Perform HTTP DELETE request and verify response
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent()); // Expect HTTP 204 No Content
    }

    /**
     * Test search by email - GET /api/students/email/{email}
     */
    @Test
    void testGetStudentByEmail() throws Exception {
        // Mock service method
        when(studentService.getStudentByEmail("john.doe@test.com"))
                .thenReturn(studentResponseDTO);

        // Perform HTTP GET request and verify response
        mockMvc.perform(get("/api/students/email/john.doe@test.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("john.doe@test.com"));
    }

    /**
     * Test validation error - POST /api/students with invalid data
     */
    @Test
    void testCreateStudentWithInvalidData() throws Exception {
        // Create invalid student (missing required fields)
        StudentRequestDTO invalidStudent = new StudentRequestDTO();
        invalidStudent.setFirstName(""); // Empty name should cause validation error
        invalidStudent.setEmail("invalid-email"); // Invalid email format

        // Perform HTTP POST request and expect validation error
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidStudent)))
                .andExpect(status().isBadRequest()); // Expect HTTP 400 Bad Request
    }
}
