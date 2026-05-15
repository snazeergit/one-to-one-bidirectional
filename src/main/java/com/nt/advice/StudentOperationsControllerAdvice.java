package com.nt.advice;

import com.nt.exception.IdCardNotFoundException;
import com.nt.exception.StudentNotFoundException;
import com.nt.model.ErrorDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class StudentOperationsControllerAdvice {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleStudentNotFoundException(StudentNotFoundException e) {
        return new ResponseEntity<>(new ErrorDetails(e.getMessage(), LocalDateTime.now(), "500"), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(IdCardNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleIdCardNotFoundException(IdCardNotFoundException e) {
        return new ResponseEntity<>(new ErrorDetails(e.getMessage(), LocalDateTime.now(), "500"), HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
