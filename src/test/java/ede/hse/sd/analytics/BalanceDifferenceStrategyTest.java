package ede.hse.sd.analytics;

import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BalanceDifferenceStrategyTest {

    @Test
    void analyze_NoOperations() {
        BalanceDifferenceStrategy strategy = new BalanceDifferenceStrategy();
        List<Operation> operations = new ArrayList<>();
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Balance Difference (from 2024-01-01 to 2024-01-31): 0.0", result);
    }

    @Test
    void analyze_OnlyIncome() {
        BalanceDifferenceStrategy strategy = new BalanceDifferenceStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 15), "Salary", "1"));
        operations.add(new Operation("2", OperationType.INCOME, "1", 50.0, LocalDate.of(2024, 1, 20), "Bonus", "1"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Balance Difference (from 2024-01-01 to 2024-01-31): 150.0", result);
    }

    @Test
    void analyze_OnlyExpense() {
        BalanceDifferenceStrategy strategy = new BalanceDifferenceStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 10), "Groceries", "1"));
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 20.0, LocalDate.of(2024, 1, 25), "Rent", "1"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Balance Difference (from 2024-01-01 to 2024-01-31): -50.0", result);
    }

    @Test
    void analyze_MixedIncomeAndExpense() {
        BalanceDifferenceStrategy strategy = new BalanceDifferenceStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 15), "Salary", "1"));
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 10), "Groceries", "1"));
        operations.add(new Operation("3", OperationType.INCOME, "1", 50.0, LocalDate.of(2024, 1, 20), "Bonus", "1"));
        operations.add(new Operation("4", OperationType.EXPENSE, "1", 20.0, LocalDate.of(2024, 1, 25), "Rent", "1"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Balance Difference (from 2024-01-01 to 2024-01-31): 100.0", result);
    }

    @Test
    void analyze_OperationsOutsideDateRange() {
        BalanceDifferenceStrategy strategy = new BalanceDifferenceStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2023, 12, 15), "Salary", "1")); // Before 'from'
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 2, 10), "Groceries", "1")); // After 'to'
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Balance Difference (from 2024-01-01 to 2024-01-31): 0.0", result);
    }
    @Test
    void analyze_OperationsOnBoundaryDates() {
        BalanceDifferenceStrategy strategy = new BalanceDifferenceStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 1), "Salary", "1")); // On 'from'
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 50.0, LocalDate.of(2024, 1, 31), "Rent", "1"));   // On 'to'
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Balance Difference (from 2024-01-01 to 2024-01-31): 50.0", result);
    }
}