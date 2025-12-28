package com.workintech.springexceptions.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentException studentException){
        StudentErrorResponse studentErrorResponse =
                new StudentErrorResponse(
                        studentException.getStatus().value(),
                        studentException.getMessage(),
                        System.currentTimeMillis());

        return new ResponseEntity<>(studentErrorResponse,studentException.getStatus());
    }

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handeleException(Exception exception){
        StudentErrorResponse errorResponse = new StudentErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                exception.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
