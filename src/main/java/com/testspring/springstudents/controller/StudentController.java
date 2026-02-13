package com.testspring.springstudents.controller;

import com.testspring.springstudents.model.Student;
import com.testspring.springstudents.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // указывает что это контроллер. Это для restful приложения. В общем случае просто @Controller.
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) { // внедрение зависимости
        this.service = service;
    }

    @GetMapping
    public List<Student> findAllStudent() {
        return service.findAllStudent();
    }

    @PostMapping
    public Student saveStudent(@RequestBody Student student) { // @RequestBody преобразует в объект
        return service.saveStudent(student);
    }

    @GetMapping("/{email}")
    public Student findByEmail(@PathVariable String email) { // @PathVariable связывает часть пути URL с параметром метода
        return service.findByEmail(email);
    }

    @PutMapping
    public Student updateStudent(@RequestBody Student student) {
        return service.updateStudent(student);
    }

    @DeleteMapping("/{email}")
    public void deleteStudent(@PathVariable String email) {
        service.deleteStudent(email);
    }

    @PostMapping("/{studentId}/group/{groupId}")
    public Student addStudentToGroup(@PathVariable Long studentId, @PathVariable Long groupId) {
        return service.assignStudentToGroup(studentId, groupId);
    }
}
