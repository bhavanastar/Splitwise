package com.example.splitwisedec2025.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel {
    private int amount;
    private String description;
    @ManyToOne
    private Group group;
    @ManyToOne
    private User addedBy;
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "expense")
    private List<ExpenseUser> expenseUsers;
    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;
}
