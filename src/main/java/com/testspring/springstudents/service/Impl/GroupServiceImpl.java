package com.testspring.springstudents.service.Impl;

import com.testspring.springstudents.model.Group;
import com.testspring.springstudents.model.Student;
import com.testspring.springstudents.repository.GroupRepository;
import com.testspring.springstudents.service.GroupService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class GroupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public List<Group> findAllGroups() {
        return groupRepository.findAll();
    }

    @Override
    public Group saveGroup(Group group) {
        return groupRepository.save(group);
    }

    @Override
    public Optional<Group> findGroupByName(String name) {
        return groupRepository.findByName(name);
    }

    @Override
    public Group updateGroup(Group group) {
        return groupRepository.save(group);
    }

    @Override
    @Transactional
    public void deleteGroup(String name) {
        groupRepository.deleteByName(name);
    }

    @Override
    public List<Student> getStudentsByGroup(long groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        return group.getStudents();
    }
}
