package ede.hse.sd.service;

import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BankAccountServiceTest {

    private BankAccountService bankAccountService;

    @BeforeEach
    void setUp() {
        bankAccountService = new BankAccountService();
    }

    @Test
    void createAccount() {
        BankAccount account = bankAccountService.createAccount("1", "Test Account", 100.0);
        assertNotNull(account);
        assertEquals("1", account.getId());
        assertEquals("Test Account", account.getName());
        assertEquals(100.0, account.getBalance());
    }

    @Test
    void getAccount() {
        bankAccountService.createAccount("1", "Test Account", 100.0);
        BankAccount account = bankAccountService.getAccount("1");
        assertNotNull(account);
        assertEquals("1", account.getId());
    }

    @Test
    void getAccountNotFound() {
        assertThrows(NoSuchElementException.class, () -> bankAccountService.getAccount("1"));
    }

    @Test
    void getAllAccounts() {
        bankAccountService.createAccount("1", "Test Account 1", 100.0);
        bankAccountService.createAccount("2", "Test Account 2", 200.0);
        List<BankAccount> accounts = bankAccountService.getAllAccounts();
        assertEquals(2, accounts.size());
    }

    @Test
    void updateAccount() {
        bankAccountService.createAccount("1", "Test Account", 100.0);
        BankAccount updatedAccount = bankAccountService.updateAccount("1", "Updated Name", 200.0);
        assertEquals("Updated Name", updatedAccount.getName());
        assertEquals(200.0, updatedAccount.getBalance());
    }

    @Test
    void updateAccountNameOnly() {
        bankAccountService.createAccount("1", "Test Account", 100.0);
        BankAccount updatedAccount = bankAccountService.updateAccount("1", "Updated Name", null);
        assertEquals("Updated Name", updatedAccount.getName());
        assertEquals(100.0, updatedAccount.getBalance());
    }

    @Test
    void updateAccountBalanceOnly() {
        bankAccountService.createAccount("1", "Test Account", 100.0);
        BankAccount updatedAccount = bankAccountService.updateAccount("1", null, 200.0);
        assertEquals("Test Account", updatedAccount.getName());
        assertEquals(200.0, updatedAccount.getBalance());
    }

    @Test
    void updateAccountNotFound() {
        assertThrows(NoSuchElementException.class, () -> bankAccountService.updateAccount("1", "Updated Name", 200.0));
    }

    @Test
    void deleteAccount() {
        bankAccountService.createAccount("1", "Test Account", 100.0);
        bankAccountService.deleteAccount("1");
        assertThrows(NoSuchElementException.class, () -> bankAccountService.getAccount("1"));
    }

    @Test
    void deleteAccountNotFound() {
        assertThrows(NoSuchElementException.class, () -> bankAccountService.deleteAccount("1"));
    }
}