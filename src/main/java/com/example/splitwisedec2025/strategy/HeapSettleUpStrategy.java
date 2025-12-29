package com.example.splitwisedec2025.strategy;

import com.example.splitwisedec2025.customObjects.Transaction;
import com.example.splitwisedec2025.models.Expense;
import com.example.splitwisedec2025.models.ExpenseUser;
import com.example.splitwisedec2025.models.ExpenseUserType;
import com.example.splitwisedec2025.models.User;
import org.springframework.stereotype.Component;

import java.util.*;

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

        PriorityQueue<Map.Entry<User, Long>> creditors =
                new PriorityQueue<>((a, b) -> Long.compare(b.getValue(), a.getValue()));

        PriorityQueue<Map.Entry<User, Long>> debtors =
                new PriorityQueue<>((a, b) -> Long.compare(a.getValue(), b.getValue()));

        for (Map.Entry<User, Long> entry : userToBalanceMap.entrySet()) {
            if (entry.getValue() > 0) creditors.add(entry);
            else if (entry.getValue() < 0) debtors.add(entry);
        }

        // STEP 3: Settle balances
        List<Transaction> transactions = new ArrayList<>();

        while (!creditors.isEmpty() && !debtors.isEmpty()) {

            Map.Entry<User, Long> creditor = creditors.poll();
            Map.Entry<User, Long> debtor = debtors.poll();

            long settleAmount = Math.min(
                    creditor.getValue(),
                    -debtor.getValue()
            );

            transactions.add(
                    new Transaction(
                            debtor.getKey(),    // pays
                            creditor.getKey(),  // receives
                            settleAmount
                    )
            );

            long remainingCredit = creditor.getValue() - settleAmount;
            long remainingDebit = debtor.getValue() + settleAmount;

            if (remainingCredit > 0) {
                creditors.add(new AbstractMap.SimpleEntry<>(
                        creditor.getKey(), remainingCredit));
            }

            if (remainingDebit < 0) {
                debtors.add(new AbstractMap.SimpleEntry<>(
                        debtor.getKey(), remainingDebit));
            }
        }

        return transactions;
    }
}
