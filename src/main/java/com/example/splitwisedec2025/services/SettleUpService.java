package com.example.splitwisedec2025.services;

import com.example.splitwisedec2025.customObjects.Transaction;
import com.example.splitwisedec2025.models.Expense;
import com.example.splitwisedec2025.models.ExpenseUser;
import com.example.splitwisedec2025.models.Group;
import com.example.splitwisedec2025.models.User;
import com.example.splitwisedec2025.repositories.ExpenseRepository;
import com.example.splitwisedec2025.repositories.ExpenseUserRepository;
import com.example.splitwisedec2025.repositories.GroupRepository;
import com.example.splitwisedec2025.repositories.UserRepository;
import com.example.splitwisedec2025.strategy.SettleUpStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SettleUpService {

    private GroupRepository groupRepository;
    private ExpenseRepository expenseRepository;
    private SettleUpStrategy settleUpStrategy;
    private UserRepository userRepository;
    private ExpenseUserRepository expenseUserRepository;

    public SettleUpService(GroupRepository groupRepository,
                                              ExpenseRepository expenseRepository,
                                              SettleUpStrategy settleUpStrategy,
                                           UserRepository userRepository,
                                           ExpenseUserRepository expenseUserRepository) {
        this.groupRepository = groupRepository;
        this.expenseRepository = expenseRepository;
        this.settleUpStrategy = settleUpStrategy;
        this.userRepository = userRepository;
        this.expenseUserRepository = expenseUserRepository;
    }

    public List<Transaction> settleUpUser(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if(optionalUser.isEmpty()) {
            throw new RuntimeException("User is invalid");
        }
        User user = optionalUser.get();
        List<ExpenseUser> expenseUsers = expenseUserRepository.findAllByUser(user);
        return null;
    }

    public List<Transaction> settleUpGroup(Long groupId) {
        Optional<Group> optionalGroup = groupRepository.findById(groupId);
        if(optionalGroup.isEmpty()) {
            throw new RuntimeException("Group not found");
        }
        Group group = optionalGroup.get();
        List<Expense> expenses = expenseRepository.findAllByGroup(group);
        return settleUpStrategy.settleUp(expenses);
    }
}
