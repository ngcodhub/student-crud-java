package com.example.demo.config;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * DataInitializer
 * 
 * This class initializes sample data in the database when the application starts.
 * It's useful for development and testing purposes.
 * 
 * @Component - Makes this a Spring component so it gets auto-detected
 * CommandLineRunner - Interface that runs code after Spring Boot application starts
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;

    /**
     * This method runs automatically when the Spring Boot application starts up.
     * It checks if the database is empty and creates sample data if needed.
     */
    @Override
    public void run(String... args) throws Exception {
        log.info("Initializing sample data...");

        // Check if data already exists (to avoid duplicates)
        if (studentRepository.count() == 0) {
            log.info("No students found in database. Creating sample data...");
            createSampleStudents();
        } else {
            log.info("Students already exist in database. Skipping data initialization.");
        }
    }

    /**
     * Creates sample student data for testing and demonstration
     */
    private void createSampleStudents() {
        // Create sample students with different courses and data
        Student student1 = new Student();
        student1.setFirstName("John");
        student1.setLastName("Doe");
        student1.setEmail("john.doe@email.com");
        student1.setAge(20);
        student1.setCourse("Computer Science");
        student1.setPhoneNumber("1234567890");
        student1.setDateOfBirth(LocalDate.of(2003, 5, 15));
        student1.setAddress("123 Main Street, City, State");
        student1.setIsActive(true);

        Student student2 = new Student();
        student2.setFirstName("Jane");
        student2.setLastName("Smith");
        student2.setEmail("jane.smith@email.com");
        student2.setAge(22);
        student2.setCourse("Business Administration");
        student2.setPhoneNumber("0987654321");
        student2.setDateOfBirth(LocalDate.of(2001, 8, 22));
        student2.setAddress("456 Oak Avenue, City, State");
        student2.setIsActive(true);

        Student student3 = new Student();
        student3.setFirstName("Mike");
        student3.setLastName("Johnson");
        student3.setEmail("mike.johnson@email.com");
        student3.setAge(19);
        student3.setCourse("Engineering");
        student3.setPhoneNumber("1122334455");
        student3.setDateOfBirth(LocalDate.of(2004, 12, 10));
        student3.setAddress("789 Pine Road, City, State");
        student3.setIsActive(true);

        Student student4 = new Student();
        student4.setFirstName("Emily");
        student4.setLastName("Davis");
        student4.setEmail("emily.davis@email.com");
        student4.setAge(21);
        student4.setCourse("Psychology");
        student4.setPhoneNumber("5566778899");
        student4.setDateOfBirth(LocalDate.of(2002, 3, 7));
        student4.setAddress("321 Elm Street, City, State");
        student4.setIsActive(false); // Inactive student for testing

        Student student5 = new Student();
        student5.setFirstName("David");
        student5.setLastName("Wilson");
        student5.setEmail("david.wilson@email.com");
        student5.setAge(23);
        student5.setCourse("Computer Science");  // Same course as student1 for testing
        student5.setPhoneNumber("9988776655");
        student5.setDateOfBirth(LocalDate.of(2000, 11, 18));
        student5.setAddress("654 Maple Drive, City, State");
        student5.setIsActive(true);

        // Save all students to database
        studentRepository.save(student1);
        studentRepository.save(student2);
        studentRepository.save(student3);
        studentRepository.save(student4);
        studentRepository.save(student5);

        log.info("Sample data created successfully!");
        log.info("Created {} students:", studentRepository.count());
        log.info("- John Doe (Computer Science, Active)");
        log.info("- Jane Smith (Business Administration, Active)");
        log.info("- Mike Johnson (Engineering, Active)");
        log.info("- Emily Davis (Psychology, Inactive)");
        log.info("- David Wilson (Computer Science, Active)");
    }
}
