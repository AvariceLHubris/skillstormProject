package com.skillstorm.etf_project.exception_handling;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;

/**
 * EtfExceptionHandler
 */
@RestControllerAdvice
public class EtfExceptionHandler {

    /*
     * Handle all uncaught errors.
     * 
     * @param ResponseStatusException Any response status error that has not yet
     * been caught.
     * 
     * @return A detailed response with appropriate status code and errors attached.
     */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseErrors(ResponseStatusException e) {
        Map<String, Object> errors = new HashMap<>();

        errors.put("status", e.getStatusCode().value());
        errors.put("message", e.getCause());
        errors.put("reason", e.getDetailMessageArguments());

        return ResponseEntity.status(e.getStatusCode()).body(errors);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationError(MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(
                error -> {
                    errors.put(error.getField(), error.getDefaultMessage());
                });

        Map<String, Object> response = new HashMap<>();
        response.put("status", 400);
        response.put("reason", "Validation Errors");
        response.put("errors", errors);

        return ResponseEntity.status(400).body(response);

    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(ValidationException e) {
        Map<String, Object> errors = new HashMap<>();

        errors.put("status", 422);
        errors.put("reason", e.getCause());
        errors.put("message", e.getMessage());

        return ResponseEntity.status(422).body(errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolationErrors(ConstraintViolationException e) {
        Map<String, Object> errors = new HashMap<>();

        errors.put("status", 422);
        errors.put("message", "Validation constraints not met.");
        errors.put("reason", e.getMessage());

        return ResponseEntity.status(422).body(errors);
    }

}
