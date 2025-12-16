package com.tcs.irctc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle InvalidOperationException
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<ErrorInfo> handleInvalidOperationException(InvalidOperationException ex) {
        ErrorInfo errorInfo = new ErrorInfo(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST, // 400 - Bad Request
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorInfo, HttpStatus.BAD_REQUEST);
    }

    // Handle ResourceNotFoundException
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorInfo> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ErrorInfo errorInfo = new ErrorInfo(
                ex.getMessage(),
                HttpStatus.NOT_FOUND, // 404 - Not Found
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorInfo, HttpStatus.NOT_FOUND);
    }

    // handle other generic exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> handleGenericException(Exception ex) {
        ErrorInfo errorInfo = new ErrorInfo(
                "An unexpected error occurred",
                HttpStatus.INTERNAL_SERVER_ERROR, // 500 - Internal Server Error
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorInfo, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
