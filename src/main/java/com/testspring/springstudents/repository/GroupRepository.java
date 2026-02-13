package com.testspring.springstudents.repository;

import com.testspring.springstudents.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GroupRepository extends JpaRepository<Group, Long> {
    Optional<Group> findByName(String name);
    void deleteByName(String name);
}
