package com.tcs.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    // Handle LaptopNotFound Exception
    @ExceptionHandler(LaptopNotFound.class)
    public ResponseEntity<ErrorInfo> handleLaptopNotFound(LaptopNotFound ex) {

        ErrorInfo errorInfo = new ErrorInfo(
                ex.getMessage(),
                HttpStatus.NOT_FOUND,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.NOT_FOUND);
    }

    // Handle all other exceptions (generic)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> handleGenericException(Exception ex) {

        ErrorInfo errorInfo = new ErrorInfo(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
