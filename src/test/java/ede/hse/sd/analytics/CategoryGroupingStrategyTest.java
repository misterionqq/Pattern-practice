package ede.hse.sd.analytics;

import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.Test;

import java.io.Console;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CategoryGroupingStrategyTest {

    @Test
    void analyze_NoOperations() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Income by Category (from 2024-01-01 to 2024-01-31):\n\nExpense by Category:\n", result);
    }

    @Test
    void analyze_SingleCategoryIncome() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 15), "Salary", "Salary"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertTrue(result.contains("Income by Category (from 2024-01-01 to 2024-01-31):\nSalary: 100.0\n"));
        assertTrue(result.contains("\nExpense by Category:\n"));
    }

    @Test
    void analyze_SingleCategoryExpense() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 10), "Groceries", "Food"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertTrue(result.contains("Income by Category (from 2024-01-01 to 2024-01-31):\n"));
        assertTrue(result.contains("\nExpense by Category:\nFood: 30.0\n"));
    }

    @Test
    void analyze_MultipleCategoriesMixed() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 15), "Salary", "Salary"));
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 10), "Groceries", "Food"));
        operations.add(new Operation("3", OperationType.INCOME, "1", 50.0, LocalDate.of(2024, 1, 20), "Bonus", "Bonus"));
        operations.add(new Operation("4", OperationType.EXPENSE, "1", 20.0, LocalDate.of(2024, 1, 25), "Rent", "Rent"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertTrue(result.contains("Income by Category (from 2024-01-01 to 2024-01-31):\nSalary: 100.0\nBonus: 50.0\n"));
        // System.out.print(result);
        assertTrue(result.contains("\nExpense by Category:\nRent: 20.0\nFood: 30.0\n"));
    }
    @Test
    void analyze_MultipleOperationsSameCategory() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 15), "Salary", "Salary"));
        operations.add(new Operation("2", OperationType.INCOME, "1", 50.0, LocalDate.of(2024, 1, 20), "Salary", "Salary"));
        operations.add(new Operation("3", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 10), "Groceries", "Food"));
        operations.add(new Operation("4", OperationType.EXPENSE, "1", 20.0, LocalDate.of(2024, 1, 25), "Groceries", "Food"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertTrue(result.contains("Income by Category (from 2024-01-01 to 2024-01-31):\nSalary: 150.0\n"));
        assertTrue(result.contains("\nExpense by Category:\nFood: 50.0\n"));
    }

    @Test
    void analyze_OperationsOutsideDateRange() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2023, 12, 15), "Salary", "Salary")); // Before 'from'
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 2, 10), "Groceries", "Food")); // After 'to'
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertEquals("Income by Category (from 2024-01-01 to 2024-01-31):\n\nExpense by Category:\n", result);
    }

    @Test
    void analyze_OperationsOnBoundaryDates() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 1), "Salary", "Salary")); // On 'from'
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 31), "Groceries", "Food")); // On 'to'
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertTrue(result.contains("Income by Category (from 2024-01-01 to 2024-01-31):\nSalary: 100.0\n"));
        assertTrue(result.contains("\nExpense by Category:\nFood: 30.0\n"));
    }

    @Test
    void analyze_SameCategoryNameDifferentType() {
        CategoryGroupingStrategy strategy = new CategoryGroupingStrategy();
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 1), "Other", "Other"));
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 30.0, LocalDate.of(2024, 1, 31), "Other", "Other"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);

        String result = strategy.analyze(operations, from, to);
        assertTrue(result.contains("Income by Category (from 2024-01-01 to 2024-01-31):\nOther: 100.0\n"));
        assertTrue(result.contains("\nExpense by Category:\nOther: 30.0\n"));
    }
}