package com.example.splitwisedec2025.strategy;

import com.example.splitwisedec2025.customObjects.Transaction;
import com.example.splitwisedec2025.models.Expense;
import com.example.splitwisedec2025.models.ExpenseUser;
import com.example.splitwisedec2025.models.ExpenseUserType;
import com.example.splitwisedec2025.models.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class HeapSettleUpStrategy implements SettleUpStrategy {
    @Override
    public List<Transaction> settleUp(List<Expense> expenses) {
        Map<User, Long> userToBalanceMap = new HashMap<>();

        for(Expense expense : expenses){
            for(ExpenseUser expenseUser : expense.getExpenseUsers()) {
                User user = expenseUser.getUser();
                int amount = expense.getAmount();
                if(expenseUser.getExpenseUserType().equals(ExpenseUserType.LENDER)) {
                    userToBalanceMap.put(user, amount + userToBalanceMap.getOrDefault(user, 0L));
                } else {
                    userToBalanceMap.put(user, userToBalanceMap.getOrDefault(user, 0L) - amount);
                }
            }
        }
        return null;
    }
}
