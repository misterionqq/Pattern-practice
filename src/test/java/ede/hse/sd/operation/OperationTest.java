package ede.hse.sd.operation;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class OperationTest {

    @Test
    void constructor_ValidArguments_CreatesObject() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        Operation operation = new Operation("789", OperationType.INCOME, "acc1", 50.0, date, "Salary", "cat3");
        assertEquals("789", operation.getId());
        assertEquals(OperationType.INCOME, operation.getType());
        assertEquals("acc1", operation.getBankAccountId());
        assertEquals(50.0, operation.getAmount());
        assertEquals(date, operation.getDate());
        assertEquals("Salary", operation.getDescription());
        assertEquals("cat3", operation.getCategoryId());
    }

    @Test
    void setAmount_ValidAmount_SetsAmount() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        Operation operation = new Operation("789", OperationType.INCOME, "acc1", 50.0, date, "Salary", "cat3");
        operation.setAmount(75.0);
        assertEquals(75.0, operation.getAmount());
    }

    @Test
    void setDescription_ValidDescription_SetsDescription() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        Operation operation = new Operation("789", OperationType.INCOME, "acc1", 50.0, date, "Salary", "cat3");
        operation.setDescription("Bonus");
        assertEquals("Bonus", operation.getDescription());
    }

    @Test
    void testToString() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        Operation operation = new Operation("789", OperationType.INCOME, "acc1", 50.0, date, "Salary", "cat3");
        String expected = "Operation{id='789', type=INCOME, bankAccountId='acc1', amount=50.0, date=2024-01-15, description='Salary', categoryId='cat3'}";
        assertEquals(expected, operation.toString());
    }
}