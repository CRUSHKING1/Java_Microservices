package com.tcs.irctc.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class ErrorInfo {

    private String message;
    private HttpStatus httpStatus;
    private LocalDateTime timestamp;
}
