package com.nt.controller;

import com.nt.entity.IdCard;
import com.nt.entity.Student;
import com.nt.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/student")
public class StudentOperationsController {

    @Autowired
    private StudentService service;


    @Operation(summary = "Register a student", description = "Onboard a student ")
    @PostMapping()
    public ResponseEntity<String> registerStudent(@RequestBody Student student) {
        String msg = service.registerStudent(student);
        return new ResponseEntity<>(msg, HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Get Student by id ", description = "Returns a Student object matching student id provided")
    @GetMapping("/{id}")
    public ResponseEntity<Student> fetchStudentById(@PathVariable Integer id) {
        Student student = service.fetchStudentById(id);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @Operation(summary = "Get all students", description = "Fetch all the students")
    @GetMapping
    public ResponseEntity<List<Student>> fetchAllStudents() {
        List<Student> studentList = service.fetchAllStudents();
        return new ResponseEntity<>(studentList, HttpStatus.OK);
    }

    @Operation(summary = "Update the student details", description = "Update the student details by providing the student id")
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudentById(@PathVariable Integer id, @RequestBody Student student) {
        String msg = service.updateStudentById(id, student);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @Operation(summary = "Update the student id status", description = "Update the student Id card status by using his id")
    @PatchMapping("/{id}/{status}")
    public ResponseEntity<String> updateStudentAddressById(@PathVariable Integer id, @PathVariable String status) {
        String msg = service.updateStudentIdCardStatusById(id, status);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @Operation(summary = "Delete the student by id", description = "Delete the student  by his id")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Integer id) {
        String msg = service.deleteStudentById(id);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

}
