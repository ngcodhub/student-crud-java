package com.example.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * ValidationErrorResponse
 * 
 * This class represents the structure of validation error responses.
 * It extends the basic error response to include field-specific validation errors.
 * 
 * This is used when @Valid annotation validation fails in controllers.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValidationErrorResponse {
    
    /**
     * Timestamp when the validation error occurred
     */
    private LocalDateTime timestamp;
    
    /**
     * HTTP status code (usually 400 for validation errors)
     */
    private int status;
    
    /**
     * HTTP status text (usually "Bad Request" for validation errors)
     */
    private String error;
    
    /**
     * General error message
     */
    private String message;
    
    /**
     * Map of field names to their specific validation error messages
     * 
     * Example:
     * {
     *   "firstName": "First name is required",
     *   "email": "Please provide a valid email address",
     *   "age": "Age must be at least 15"
     * }
     */
    private Map<String, String> validationErrors;
    
    /**
     * API path where the validation error occurred
     */
    private String path;
}
