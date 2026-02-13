package com.testspring.springstudents.service;

import com.testspring.springstudents.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

public interface StudentService {

    List<Student> findAllStudent();
    Student saveStudent(Student student);
    Student findByEmail(String email);
    Student updateStudent(Student student);
    void deleteStudent(String email);
    Student assignStudentToGroup(Long studentId, Long groupId);
}
