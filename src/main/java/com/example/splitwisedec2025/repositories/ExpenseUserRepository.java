package com.example.splitwisedec2025.repositories;

import com.example.splitwisedec2025.models.ExpenseUser;
import com.example.splitwisedec2025.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface ExpenseUserRepository extends JpaRepository<ExpenseUser, Long> {
    List<ExpenseUser> findAllByUser(User user);
}
