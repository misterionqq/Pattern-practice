package ede.hse.sd.analytics;

import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;

import java.time.LocalDate;
import java.util.List;

public class OperationsCountStrategy implements AnalyticsStrategy{
    @Override
    public String analyze(List<Operation> operations, LocalDate from, LocalDate to) {
        long incomeCount = 0;
        long expenseCount = 0;

        for (Operation operation : operations) {
            if (!operation.getDate().isBefore(from) && !operation.getDate().isAfter(to)) {
                if (operation.getType() == OperationType.INCOME) {
                    incomeCount ++;
                } else {
                    expenseCount ++;
                }
            }
        }
        return "Total income operations (from " + from + " to " + to + "): " + incomeCount + "\n" +
                "Total expense operations (from " + from + " to " + to + "): " + expenseCount;
    }
}