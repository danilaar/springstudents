package com.testspring.springstudents.service.Impl;

import com.testspring.springstudents.model.Group;
import com.testspring.springstudents.model.Student;
import com.testspring.springstudents.repository.GroupRepository;
import com.testspring.springstudents.repository.StudentRepository;
import com.testspring.springstudents.service.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repository;
    private final GroupRepository groupRepository;

    public StudentServiceImpl(StudentRepository repository, GroupRepository groupRepository) {
        this.repository = repository;
        this.groupRepository = groupRepository;
    }

    @Override
    public List<Student> findAllStudent() {
        return repository.findAll();
    }

    @Override
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    @Override
    public Student findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public Student updateStudent(Student student) {
        return repository.save(student);
    }

    @Override
    @Transactional
    public void deleteStudent(String email) {
        repository.deleteByEmail(email);
    }

    @Override
    public Student assignStudentToGroup(Long studentId, Long groupId) {
        Student student = repository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        student.setGroup(group);
        return repository.save(student);
    }
}
