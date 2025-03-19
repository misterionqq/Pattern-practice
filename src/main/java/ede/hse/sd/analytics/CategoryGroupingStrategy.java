package ede.hse.sd.analytics;

import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryGroupingStrategy implements AnalyticsStrategy {
    @Override
    public String analyze(List<Operation> operations, LocalDate from, LocalDate to) {
        Map<String, Double> incomeByCategory = new HashMap<>();
        Map<String, Double> expenseByCategory = new HashMap<>();

        for (Operation operation : operations) {
            if (operation.getDate().isBefore(from) || operation.getDate().isAfter(to)) {
                continue;
            }
            if (operation.getType() == OperationType.INCOME) {
                incomeByCategory.merge(operation.getCategoryId(), operation.getAmount(), Double::sum);
            } else {
                expenseByCategory.merge(operation.getCategoryId(), operation.getAmount(), Double::sum);
            }
        }

        StringBuilder result = new StringBuilder();
        result.append("Income by Category (from ").append(from).append(" to ").append(to).append("):\n");
        incomeByCategory.forEach((category, amount) -> result.append(category).append(": ").append(amount).append("\n"));

        result.append("\nExpense by Category:\n");
        expenseByCategory.forEach((category, amount) -> result.append(category).append(": ").append(amount).append("\n"));

        return result.toString();
    }
}