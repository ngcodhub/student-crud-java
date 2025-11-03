package com.example.demo.service.impl;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * StudentServiceImpl - Implementation of StudentService
 * 
 * This class contains the actual business logic for student operations.
 * 
 * Annotations explained:
 * @Service - Marks this as a service component for Spring
 * @RequiredArgsConstructor - Lombok generates constructor for final fields
 * @Slf4j - Lombok generates a logger field for logging
 * @Transactional - Ensures database operations are atomic
 */
@Service
@RequiredArgsConstructor  // Lombok generates constructor for final fields
@Slf4j  // Lombok generates logger: private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);
public class StudentServiceImpl implements StudentService {

    /**
     * Repository dependency injection
     * 'final' ensures this field is set during construction and never changes
     * @RequiredArgsConstructor creates constructor that sets this field
     */
    private final StudentRepository studentRepository;

    /**
     * CREATE OPERATION
     * 
     * Creates a new student in the database
     */
    @Override
    @Transactional  // Ensures atomicity - either all operations succeed or all fail
    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO) {
        log.info("Creating new student with email: {}", studentRequestDTO.getEmail());

        // Step 1: Validate email uniqueness
        if (studentRepository.existsByEmail(studentRequestDTO.getEmail())) {
            log.error("Email already exists: {}", studentRequestDTO.getEmail());
            throw new RuntimeException("Student with email " + studentRequestDTO.getEmail() + " already exists");
        }

        // Step 2: Convert DTO to Entity
        Student student = convertDtoToEntity(studentRequestDTO);

        // Step 3: Save to database
        Student savedStudent = studentRepository.save(student);
        log.info("Student created successfully with ID: {}", savedStudent.getId());

        // Step 4: Convert Entity to Response DTO and return
        return convertEntityToResponseDto(savedStudent);
    }

    /**
     * READ OPERATION - Get by ID
     */
    @Override
    @Transactional(readOnly = true)  // Read-only transaction for better performance
    public StudentResponseDTO getStudentById(Long id) {
        log.info("Fetching student with ID: {}", id);

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with ID: {}", id);
                    return new RuntimeException("Student not found with ID: " + id);
                });

        log.info("Student found: {}", student.getEmail());
        return convertEntityToResponseDto(student);
    }

    /**
     * READ OPERATION - Get all students
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAllStudents() {
        log.info("Fetching all students");

        List<Student> students = studentRepository.findAll();
        log.info("Found {} students", students.size());

        // Convert list of entities to list of DTOs using Java Streams
        return students.stream()
                .map(this::convertEntityToResponseDto)  // Method reference
                .collect(Collectors.toList());
    }

    /**
     * UPDATE OPERATION
     */
    @Override
    @Transactional
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO) {
        log.info("Updating student with ID: {}", id);

        // Step 1: Check if student exists
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with ID: {}", id);
                    return new RuntimeException("Student not found with ID: " + id);
                });

        // Step 2: Check email uniqueness (only if email is being changed)
        if (!existingStudent.getEmail().equals(studentRequestDTO.getEmail()) 
            && studentRepository.existsByEmail(studentRequestDTO.getEmail())) {
            log.error("Email already exists: {}", studentRequestDTO.getEmail());
            throw new RuntimeException("Student with email " + studentRequestDTO.getEmail() + " already exists");
        }

        // Step 3: Update existing student with new data
        updateEntityFromDto(existingStudent, studentRequestDTO);

        // Step 4: Save updated student
        Student updatedStudent = studentRepository.save(existingStudent);
        log.info("Student updated successfully with ID: {}", updatedStudent.getId());

        return convertEntityToResponseDto(updatedStudent);
    }

    /**
     * DELETE OPERATION
     */
    @Override
    @Transactional
    public void deleteStudent(Long id) {
        log.info("Deleting student with ID: {}", id);

        // Check if student exists before deleting
        if (!studentRepository.existsById(id)) {
            log.error("Student not found with ID: {}", id);
            throw new RuntimeException("Student not found with ID: " + id);
        }

        studentRepository.deleteById(id);
        log.info("Student deleted successfully with ID: {}", id);
    }

    /**
     * SEARCH OPERATIONS
     */
    @Override
    @Transactional(readOnly = true)
    public StudentResponseDTO getStudentByEmail(String email) {
        log.info("Fetching student with email: {}", email);

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Student not found with email: {}", email);
                    return new RuntimeException("Student not found with email: " + email);
                });

        return convertEntityToResponseDto(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getStudentsByCourse(String course) {
        log.info("Fetching students by course: {}", course);

        List<Student> students = studentRepository.findByCourse(course);
        log.info("Found {} students in course: {}", students.size(), course);

        return students.stream()
                .map(this::convertEntityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getActiveStudents() {
        log.info("Fetching active students");

        List<Student> activeStudents = studentRepository.findByIsActive(true);
        log.info("Found {} active students", activeStudents.size());

        return activeStudents.stream()
                .map(this::convertEntityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getInactiveStudents() {
        log.info("Fetching inactive students");

        List<Student> inactiveStudents = studentRepository.findByIsActive(false);
        log.info("Found {} inactive students", inactiveStudents.size());

        return inactiveStudents.stream()
                .map(this::convertEntityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> searchStudentsByName(String name) {
        log.info("Searching students by name: {}", name);

        List<Student> students = studentRepository.findByFullNameContaining(name);
        log.info("Found {} students matching name: {}", students.size(), name);

        return students.stream()
                .map(this::convertEntityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getStudentsByAgeRange(Integer minAge, Integer maxAge) {
        log.info("Fetching students by age range: {} - {}", minAge, maxAge);

        List<Student> students = studentRepository.findByAgeBetween(minAge, maxAge);
        log.info("Found {} students in age range {} - {}", students.size(), minAge, maxAge);

        return students.stream()
                .map(this::convertEntityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * STATUS UPDATE OPERATION
     */
    @Override
    @Transactional
    public StudentResponseDTO updateStudentStatus(Long id, Boolean isActive) {
        log.info("Updating student status for ID: {}, new status: {}", id, isActive);

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with ID: {}", id);
                    return new RuntimeException("Student not found with ID: " + id);
                });

        student.setIsActive(isActive);
        Student updatedStudent = studentRepository.save(student);

        log.info("Student status updated successfully for ID: {}", id);
        return convertEntityToResponseDto(updatedStudent);
    }

    /**
     * UTILITY OPERATIONS
     */
    @Override
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public Long getStudentCountByCourse(String course) {
        return studentRepository.countByCourse(course);
    }

    @Override
    @Transactional(readOnly = true)
    public Long getActiveStudentCount() {
        return studentRepository.countByIsActive(true);
    }

    // ========== PRIVATE HELPER METHODS ==========

    /**
     * Convert StudentRequestDTO to Student Entity
     * This method maps data from DTO to Entity for database operations
     */
    private Student convertDtoToEntity(StudentRequestDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        student.setCourse(dto.getCourse());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setAddress(dto.getAddress());
        student.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);
        return student;
    }

    /**
     * Convert Student Entity to StudentResponseDTO
     * This method maps data from Entity to DTO for API responses
     */
    private StudentResponseDTO convertEntityToResponseDto(Student student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse(),
                student.getPhoneNumber(),
                student.getDateOfBirth(),
                student.getAddress(),
                student.getIsActive()
        );
    }

    /**
     * Update existing Student Entity with data from StudentRequestDTO
     * This method is used during update operations
     */
    private void updateEntityFromDto(Student student, StudentRequestDTO dto) {
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        student.setCourse(dto.getCourse());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setAddress(dto.getAddress());
        if (dto.getIsActive() != null) {
            student.setIsActive(dto.getIsActive());
        }
    }
}
