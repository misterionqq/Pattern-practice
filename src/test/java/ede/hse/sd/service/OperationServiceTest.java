package ede.hse.sd.service;

import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OperationServiceTest {

    private OperationService operationService;

    @Mock
    private BankAccountService bankAccountService;

    @Mock
    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        operationService = new OperationService(bankAccountService, categoryService);
    }

    @Test
    void createOperationIncome() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.INCOME, "Salary");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        Operation operation = operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1");

        assertNotNull(operation);
        assertEquals("1", operation.getId());
        assertEquals(OperationType.INCOME, operation.getType());
        assertEquals(150.0, account.getBalance());
    }

    @Test
    void createOperationExpense() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.EXPENSE, "Food");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        Operation operation = operationService.createOperation("1", OperationType.EXPENSE, "1",
                50.0, LocalDate.now(), "Test Expense", "1");

        assertNotNull(operation);
        assertEquals(50.0, account.getBalance());
    }

    @Test
    void createOperationAccountNotFound() {
        when(bankAccountService.getAccount("1")).thenThrow(new NoSuchElementException());

        assertThrows(NoSuchElementException.class, () -> operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1"));
    }
    @Test
    void createOperationCategoryNotFound() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1"));
    }


    @Test
    void getOperation() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.INCOME, "Salary");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1");
        Operation operation = operationService.getOperation("1");
        assertNotNull(operation);
        assertEquals("1", operation.getId());
    }

    @Test
    void getOperationNotFound() {
        assertThrows(NoSuchElementException.class, () -> operationService.getOperation("1"));
    }

    @Test
    void getAllOperations() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.INCOME, "Salary");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1");
        operationService.createOperation("2", OperationType.EXPENSE, "1",
                20.0, LocalDate.now(), "Test Expense", "1");

        List<Operation> operations = operationService.getAllOperations();
        assertEquals(2, operations.size());
    }

    @Test
    void updateOperation() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.INCOME, "Salary");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        Operation operation = operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1");

        assertEquals(150, account.getBalance());

        Operation updatedOperation = operationService.updateOperation("1", 30.0, "Updated Description");

        assertEquals(130.0, account.getBalance());
        assertEquals("Updated Description", updatedOperation.getDescription());
    }

    @Test
    void updateOperation_amountNull() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.INCOME, "Salary");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        Operation operation = operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1");

        assertEquals(150, account.getBalance());

        Operation updatedOperation = operationService.updateOperation("1", null, "Updated Description");

        assertEquals(150.0, account.getBalance());
        assertEquals("Updated Description", updatedOperation.getDescription());
    }

    @Test
    void updateOperationNotFound() {
        when(bankAccountService.getAccount(anyString())).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> operationService.updateOperation("1", 30.0, "Updated Description"));
    }

    @Test
    void deleteOperation() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.INCOME, "Salary");

        when(bankAccountService.getAccount("1")).thenReturn(account);
        when(categoryService.getCategory("1")).thenReturn(category);

        operationService.createOperation("1", OperationType.INCOME, "1",
                50.0, LocalDate.now(), "Test Income", "1");
        operationService.deleteOperation("1");
        assertThrows(NoSuchElementException.class, () -> operationService.getOperation("1"));
        assertEquals(100, account.getBalance());
    }

    @Test
    void deleteOperationNotFound() {
        when(bankAccountService.getAccount(anyString())).thenThrow(new NoSuchElementException());

        assertThrows(NoSuchElementException.class, () -> operationService.deleteOperation("1"));
    }
}