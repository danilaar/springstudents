package com.testspring.springstudents.model;

import jakarta.persistence.*;
import lombok.*;

@Data // аннотация из lombok для геттеров, сеттеров, конструкторов
//@Builder // для работы с объектами. См. StudentService
@Entity // чтобы хибернейт мог манипулировать этим объектом
public class Student {
    @Id // primary key
    @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    @Column(unique=true) // email будет уникальным
    private String email;
    private int age;
    @ManyToOne
    @JoinColumn(name = "group_id") // имя колонки в таблице student
    private Group group;

}
