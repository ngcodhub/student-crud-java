package com.example.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * ErrorResponse
 * 
 * This class represents the structure of error responses sent to clients.
 * It provides consistent error information across all API endpoints.
 * 
 * This follows REST API best practices for error responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
    
    /**
     * Timestamp when the error occurred
     */
    private LocalDateTime timestamp;
    
    /**
     * HTTP status code (400, 404, 500, etc.)
     */
    private int status;
    
    /**
     * HTTP status text (Bad Request, Not Found, Internal Server Error, etc.)
     */
    private String error;
    
    /**
     * Detailed error message for developers/users
     */
    private String message;
    
    /**
     * API path where the error occurred
     */
    private String path;
}
