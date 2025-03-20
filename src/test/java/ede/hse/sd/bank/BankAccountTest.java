package ede.hse.sd.bank;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void constructor_ValidArguments_CreatesObject() {
        BankAccount account = new BankAccount("123", "Test Account", 100.50);
        assertEquals("123", account.getId());
        assertEquals("Test Account", account.getName());
        assertEquals(100.50, account.getBalance());
    }

    @Test
    void setName_ValidName_SetsName() {
        BankAccount account = new BankAccount("123", "Test Account", 100.50);
        account.setName("New Name");
        assertEquals("New Name", account.getName());
    }

    @Test
    void setBalance_ValidBalance_SetsBalance() {
        BankAccount account = new BankAccount("123", "Test Account", 100.50);
        account.setBalance(250.75);
        assertEquals(250.75, account.getBalance());
    }

    @Test
    void testToString() {
        BankAccount account = new BankAccount("123", "Test Account", 100.50);
        String expected = "BankAccount{id='123', name='Test Account', balance=100.5}";
        assertEquals(expected, account.toString());
    }
}