package com.example.splitwisedec2025.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class ExpenseUser extends BaseModel {
    private int amount;
    private Currency currency;
    @ManyToOne
    private User user;
    @ManyToOne
    private Expense expense;
    private ExpenseUserType expenseUserType;
}
