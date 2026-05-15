package com.nt.service;

import com.nt.entity.IdCard;
import com.nt.entity.Student;

import java.util.List;

public interface StudentService {
    public String registerStudent(Student student);
    public Student fetchStudentById(Integer id);
    public List<Student> fetchAllStudents();
    public String updateStudentById(Integer id, Student student);
    public String updateStudentIdCardStatusById(Integer id, String status);
    public String deleteStudentById(Integer id);
}
