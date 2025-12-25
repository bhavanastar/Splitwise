package com.example.splitwisedec2025.repositories;

import com.example.splitwisedec2025.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface GroupRepository extends JpaRepository<Group, Long> {
}
