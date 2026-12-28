package com.example.task.manager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            ResourceNotFoundException.class)
    public ResponseEntity<ApiError>
    handleResourceNotFound(
            ResourceNotFoundException ex) {

        ApiError error =
                new ApiError(
                        LocalDateTime.now(),
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage()
                );

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(
            UserAlreadyExistsException.class)
    public ResponseEntity<ApiError>
    handleUserExists(
            UserAlreadyExistsException ex) {

        ApiError error =
                new ApiError(
                        LocalDateTime.now(),
                        HttpStatus.CONFLICT.value(),
                        ex.getMessage()
                );

        return new ResponseEntity<>(
                error,
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(
            InvalidCredentialsException.class)
    public ResponseEntity<ApiError>
    handleInvalidCredentials(
            InvalidCredentialsException ex) {

        ApiError error =
                new ApiError(
                        LocalDateTime.now(),
                        HttpStatus.UNAUTHORIZED.value(),
                        ex.getMessage()
                );

        return new ResponseEntity<>(
                error,
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError>
    handleGlobal(Exception ex) {

        ApiError error =
                new ApiError(
                        LocalDateTime.now(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        ex.getMessage()
                );

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
    @ExceptionHandler(IllegalStateException.class)
public ResponseEntity<ApiError> handleIllegalState(
        IllegalStateException ex) {

    ApiError error = new ApiError(
            LocalDateTime.now(),
            HttpStatus.CONFLICT.value(),
            ex.getMessage()
    );

    return new ResponseEntity<>(
            error,
            HttpStatus.CONFLICT
    );
}
}
