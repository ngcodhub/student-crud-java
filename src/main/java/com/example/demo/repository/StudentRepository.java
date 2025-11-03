package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * StudentRepository Interface
 * 
 * This interface extends JpaRepository which provides basic CRUD operations.
 * We don't need to implement these methods - Spring Data JPA automatically
 * provides implementations at runtime.
 * 
 * JpaRepository<Student, Long> means:
 * - Student: The entity type this repository manages
 * - Long: The type of the entity's primary key (ID field)
 * 
 * Automatic methods provided by JpaRepository:
 * - save(entity) - Create or Update
 * - findById(id) - Find by primary key
 * - findAll() - Get all records
 * - deleteById(id) - Delete by primary key
 * - delete(entity) - Delete entity
 * - count() - Count total records
 * - existsById(id) - Check if record exists
 */
@Repository  // Marks this as a repository component for Spring
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Custom Query Methods
     * 
     * Spring Data JPA can automatically implement methods based on method names.
     * These are called "Query Methods" or "Finder Methods"
     */

    /**
     * Find student by email address
     * Method name pattern: findBy + FieldName
     * Spring automatically generates: SELECT * FROM students WHERE email = ?
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find students by course
     * Returns a list because multiple students can have same course
     */
    List<Student> findByCourse(String course);

    /**
     * Find students by active status
     * Useful to get only active or inactive students
     */
    List<Student> findByIsActive(Boolean isActive);

    /**
     * Find students by first name (case-insensitive)
     * IgnoreCase makes the search case-insensitive
     */
    List<Student> findByFirstNameIgnoreCase(String firstName);

    /**
     * Find students by last name containing a substring
     * Containing means it will match partial strings
     * Example: findByLastNameContaining("son") will match "Johnson", "Anderson", etc.
     */
    List<Student> findByLastNameContaining(String lastName);

    /**
     * Find students by age range
     * Between includes both boundary values
     */
    List<Student> findByAgeBetween(Integer minAge, Integer maxAge);

    /**
     * Find students by multiple criteria
     * This combines course and active status
     */
    List<Student> findByCourseAndIsActive(String course, Boolean isActive);

    /**
     * Custom JPQL (Java Persistence Query Language) Query
     * 
     * When method names become too complex, we can write custom queries.
     * @Query annotation allows us to write custom JPQL or native SQL queries.
     * 
     * JPQL vs SQL:
     * - JPQL uses entity names and field names (Student, firstName)
     * - SQL uses table names and column names (students, first_name)
     */
    @Query("SELECT s FROM Student s WHERE s.firstName LIKE %:name% OR s.lastName LIKE %:name%")
    List<Student> findByFullNameContaining(@Param("name") String name);

    /**
     * Custom query to find students by course with case-insensitive search
     */
    @Query("SELECT s FROM Student s WHERE LOWER(s.course) LIKE LOWER(CONCAT('%', :course, '%'))")
    List<Student> findByCourseIgnoreCase(@Param("course") String course);

    /**
     * Count students by course
     * Returns number of students in a specific course
     */
    Long countByCourse(String course);

    /**
     * Count active students
     */
    Long countByIsActive(Boolean isActive);

    /**
     * Check if email exists (useful for validation)
     * Returns true if email already exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Native SQL Query Example
     * 
     * Sometimes you need to write raw SQL queries for complex operations
     * nativeQuery = true tells Spring this is SQL, not JPQL
     */
    @Query(value = "SELECT * FROM students WHERE age > :age ORDER BY age ASC", nativeQuery = true)
    List<Student> findStudentsOlderThan(@Param("age") Integer age);

    /**
     * Custom query to get students with pagination-like functionality
     * This gets top N students by course
     */
    List<Student> findTop5ByCourseOrderByFirstNameAsc(String course);

    /**
     * Delete students by course
     * This is a modifying query, so it needs additional annotations in service layer
     */
    void deleteByCourse(String course);
}
