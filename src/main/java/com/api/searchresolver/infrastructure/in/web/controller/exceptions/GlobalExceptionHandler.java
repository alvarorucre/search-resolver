package com.api.searchresolver.infrastructure.in.web.controller.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

// Global exception handler to manage and format API error responses
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArguments(IllegalArgumentException ex) {

        ApiError apiError = new ApiError(
                LocalDateTime.now(),
                400,
                "Invalid argument",
                ex.getMessage(),
                null
        );
        return ResponseEntity.badRequest().body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationErrors(MethodArgumentNotValidException ex) {

        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .toList();

        ApiError apiError = new ApiError(
                LocalDateTime.now(),
                400,
                "Validation Error",
                String.join(", ", errors),
                null
        );
        return ResponseEntity.badRequest().body(apiError);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneral(Exception ex) {

        String cause = (ex.getCause() != null)
                ? ex.getCause().toString()
                : "none";

        ApiError apiError = new ApiError(
                LocalDateTime.now(),
                500,
                ex.getClass().getSimpleName(),
                ex.getMessage(),
                cause
        );

        return ResponseEntity.status(500).body(apiError);
    }

}
