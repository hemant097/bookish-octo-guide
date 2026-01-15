package com.example.demo.Advices;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.Exception.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> resourceNotFound(ResourceNotFoundException rnfe) {
    	
    	System.out.println("arrived in method1");
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());

    }
    
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> otherExceptions(Exception rnfe) {
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(rnfe.getMessage());

    }
    
}
