package com.jsp.springboot.ems.utility;

import com.jsp.springboot.ems.exception.EmployeeNotFoundByIdException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationHandler {

    @ExceptionHandler(EmployeeNotFoundByIdException.class)
    public ResponseEntity<ErrorStructure<String>> handleEmployeeNotFoundById(EmployeeNotFoundByIdException ex) {
        ErrorStructure<String> errorStructure = new ErrorStructure<>();
        errorStructure.setErrorCode(HttpStatus.NOT_FOUND.value());
        errorStructure.setErrorMessage(ex.getMessage());
        errorStructure.setError("Employee data not found");

        return new ResponseEntity<>(errorStructure, HttpStatus.NOT_FOUND);
    }
}
