package com.nt.service;

import com.nt.entity.IdCard;
import com.nt.entity.Student;
import com.nt.exception.StudentNotFoundException;
import com.nt.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repository;

    @Override
    public String registerStudent(Student student) {
        /*
         Set the bidirectional relationship between Student and IdCard. This is necessary to ensure that
         when we save the Student, the associated IdCard is also saved correctly. If the student has an IdCard,
         set the student reference in the IdCard. This ensures that the relationship is properly maintained in the database.
         This is important because we have a bidirectional relationship between Student and IdCard.
         */
        student.getCard().setStudent(student);
        Student student1 = repository.save(student);
        return (student1 != null) ? "Student Registered" : "Student Registration Failed";
    }

    @Override
    public Student fetchStudentById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " is not found"));
    }

    @Override
    public List<Student> fetchAllStudents() {
        return repository.findAll();
    }

    @Override
    public String updateStudentById(Integer id, Student student) {
        Student student1 = repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " is not found"));
        student1.setName(student.getName());
        student1.setBranch(student.getBranch());
        student1.setCard(student.getCard());
        repository.save(student1);
        return "Student with id " + id + " is updated";
    }

    @Override
    public String updateStudentIdCardStatusById(Integer id, String status) {
        Student student1 = repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " is not found"));
        IdCard card = student1.getCard();
        card.setStatus(status);
        repository.save(student1);
        return "Student with id " + id + " IdCard is updated";
    }

    @Override
    public String deleteStudentById(Integer id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException("Student with id " + id + " is not found");
        }
        repository.deleteById(id);
        return "Student with id " + id + " is deleted";
    }

}
