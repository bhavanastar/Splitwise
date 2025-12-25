package com.example.splitwisedec2025.repositories;

import com.example.splitwisedec2025.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
