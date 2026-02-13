package com.testspring.springstudents.controller;

import com.testspring.springstudents.model.Group;
import com.testspring.springstudents.model.Student;
import com.testspring.springstudents.service.GroupService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/groups")
public class GroupController {

    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @GetMapping
    public List<Group> getAllGroups() {
        return groupService.findAllGroups();
    }

    @PostMapping
    public Group saveGroup(@RequestBody Group group) {
        return groupService.saveGroup(group);
    }

    @GetMapping("/{name}")
    public Optional<Group> findGroupByName(@PathVariable String name) {
        return groupService.findGroupByName(name);
    }

    @PutMapping
    public Group updateGroup(@RequestBody Group group) {
        return groupService.updateGroup(group);
    }

    @DeleteMapping("/{name}")
    public void deleteGroup(@PathVariable String name) {
        groupService.deleteGroup(name);
    }

    @GetMapping("/{groupId}/students")
    public List<Student> getStudentsByGroup(@PathVariable Long groupId) {
        return groupService.getStudentsByGroup(groupId);
    }

}
