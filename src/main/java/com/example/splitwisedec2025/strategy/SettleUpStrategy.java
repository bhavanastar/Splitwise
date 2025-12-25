package com.example.splitwisedec2025.strategy;

import com.example.splitwisedec2025.customObjects.Transaction;
import com.example.splitwisedec2025.models.Expense;

import java.util.List;

public interface SettleUpStrategy {

    List<Transaction> settleUp(List<Expense> expenses);
}
