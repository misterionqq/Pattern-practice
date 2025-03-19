package ede.hse.sd.analytics;

import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;

import java.time.LocalDate;
import java.util.List;

public class BalanceDifferenceStrategy implements AnalyticsStrategy {
    @Override
    public String analyze(List<Operation> operations, LocalDate from, LocalDate to) {
        double income = 0;
        double expense = 0;

        for (Operation operation : operations) {
            if (!operation.getDate().isBefore(from) && !operation.getDate().isAfter(to)) {
                if (operation.getType() == OperationType.INCOME) {
                    income += operation.getAmount();
                } else {
                    expense += operation.getAmount();
                }
            }
        }
        return "Balance Difference (from " + from + " to " + to + "): " + (income - expense);
    }
}