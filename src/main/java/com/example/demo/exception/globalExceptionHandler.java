package com.example.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class globalExceptionHandler {
    
    // handle response error not found
    @ExceptionHandler
    public ResponseEntity<String> handleDataNotFoundException(dataNotFound ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    // handle response error bad request
    @ExceptionHandler
    public ResponseEntity<String> handleBadRequestException(badRequest ex) {
        return ResponseEntity.status(400).body(ex.getMessage());
    }

    // handle response error unauthorized request
    @ExceptionHandler
    public ResponseEntity<String> handleUnauthorizedException(unauthorized ex) {
        return ResponseEntity.status(401).body(ex.getMessage());
    }

    // handle response error internal server error
    @ExceptionHandler
    public ResponseEntity<String> handleInternalServerErrorException(Exception ex) {
        return ResponseEntity.status(500).body(ex.getMessage());
    }

}
