package com.testspring.springstudents.repository;

import com.testspring.springstudents.model.Student;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

// аннотация @Repository не требуется, т.к. уже есть в jpa
//@Profile("prod")
public interface StudentRepository extends JpaRepository<Student, Long> {
    void deleteByEmail(String email);
    Student findByEmail(String email);
}
