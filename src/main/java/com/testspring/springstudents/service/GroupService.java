package com.testspring.springstudents.service;

import com.testspring.springstudents.model.Group;
import com.testspring.springstudents.model.Student;

import java.util.List;
import java.util.Optional;

public interface GroupService {
    List<Group> findAllGroups();
    Group saveGroup(Group group);
    Optional<Group> findGroupByName(String name);
    Group updateGroup(Group group);
    void deleteGroup(String name);
    List<Student> getStudentsByGroup(long groupId);
}
