package com.example.splitwisedec2025.repositories;

import com.example.splitwisedec2025.models.Expense;
import com.example.splitwisedec2025.models.Group;
import com.example.splitwisedec2025.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByGroup(Group group);
}
