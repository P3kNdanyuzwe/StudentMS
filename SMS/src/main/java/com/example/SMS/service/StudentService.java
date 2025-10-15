package com.example.SMS.service;

import com.example.SMS.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> getAllStudents();

    Optional<Student> getStudentById(Long id);

    Optional<Student> getStudentByEmail(String email);

    Student saveStudent(Student student);

    void deleteStudent(Long id);
}

