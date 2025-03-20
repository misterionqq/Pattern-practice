package ede.hse.sd.facade;

import ede.hse.sd.analytics.AnalyticsStrategy;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.export.DataVisitor;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FinanceFacadeProxyTest {

    private FinanceFacadeProxy financeFacadeProxy;
    private FinanceFacade realFacade;

    @BeforeEach
    void setUp() {
        realFacade = mock(FinanceFacade.class);
        financeFacadeProxy = new FinanceFacadeProxy(realFacade);
    }

    @Test
    void getAllOperations_CacheNotUsed() {
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.now(), "Test", "1"));
        when(realFacade.getAllOperations()).thenReturn(operations);

        List<Operation> result = financeFacadeProxy.getAllOperations();

        assertEquals(operations, result);
        verify(realFacade, times(1)).getAllOperations();
    }

    @Test
    void getAllOperations_CacheUsed() {
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.now(), "Test", "1"));
        when(realFacade.getAllOperations()).thenReturn(operations);

        financeFacadeProxy.getAllOperations();

        List<Operation> result = financeFacadeProxy.getAllOperations();

        assertEquals(operations, result);
        verify(realFacade, times(1)).getAllOperations();
    }

    @Test
    void getAllOperations_CacheExpired() throws InterruptedException {
        List<Operation> operations1 = new ArrayList<>();
        operations1.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.now(), "Test1", "1"));

        List<Operation> operations2 = new ArrayList<>();
        operations2.add(new Operation("2", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test2", "1"));

        when(realFacade.getAllOperations()).thenReturn(operations1, operations2);

        financeFacadeProxy.getAllOperations();

        java.lang.reflect.Field field = null;
        try{
            field = financeFacadeProxy.getClass().getDeclaredField("cacheTimestamp");
            field.setAccessible(true);
            field.set(financeFacadeProxy, LocalDateTime.now().minusMinutes(10));
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        List<Operation> result = financeFacadeProxy.getAllOperations();

        assertEquals(operations2, result);
        verify(realFacade, times(2)).getAllOperations();
    }



    @Test
    void createBankAccount() {
        financeFacadeProxy.createBankAccount("1", "Test", 100);
        verify(realFacade, times(1)).createBankAccount("1", "Test", 100);
    }

    @Test
    void getBankAccount() {
        BankAccount bankAccount = new BankAccount("1", "Test", 100);
        when(realFacade.getBankAccount("1")).thenReturn(bankAccount);
        BankAccount getAccount = financeFacadeProxy.getBankAccount("1");
        assertEquals(bankAccount, getAccount);
        verify(realFacade, times(1)).getBankAccount("1");
    }

    @Test
    void getBankAccount_NotFound(){
        when(realFacade.getBankAccount("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.getBankAccount("1"));
        verify(realFacade, times(1)).getBankAccount("1");
    }

    @Test
    void getAllBankAccounts() {
        financeFacadeProxy.getAllBankAccounts();
        verify(realFacade, times(1)).getAllBankAccounts();
    }

    @Test
    void updateBankAccount() {
        BankAccount bankAccount = new BankAccount("1", "Test", 100);
        when(realFacade.updateBankAccount("1", "TestUpdate", 200.0)).thenReturn(bankAccount);
        BankAccount updatedAccount = financeFacadeProxy.updateBankAccount("1", "TestUpdate", 200.0);
        assertEquals(bankAccount, updatedAccount);
        verify(realFacade, times(1)).updateBankAccount("1", "TestUpdate", 200.0);
    }
    @Test
    void updateBankAccount_NotFound(){
        when(realFacade.updateBankAccount("1", "TestUpdate", 100.0)).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.updateBankAccount("1", "TestUpdate", 100.0));
        verify(realFacade, times(1)).updateBankAccount("1", "TestUpdate", 100.0);
    }


    @Test
    void deleteBankAccount() {
        financeFacadeProxy.deleteBankAccount("1");
        verify(realFacade, times(1)).deleteBankAccount("1");
    }

    @Test
    void deleteBankAccount_NotFound(){
        doThrow(new NoSuchElementException()).when(realFacade).deleteBankAccount("1");
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.deleteBankAccount("1"));
        verify(realFacade, times(1)).deleteBankAccount("1");
    }

    @Test
    void createCategory() {
        Category category = new Category("1", CategoryType.EXPENSE, "Food");
        when(realFacade.createCategory("1", CategoryType.EXPENSE, "Food")).thenReturn(category);
        Category createdCategory = financeFacadeProxy.createCategory("1", CategoryType.EXPENSE, "Food");
        assertEquals(category, createdCategory);
        verify(realFacade, times(1)).createCategory("1", CategoryType.EXPENSE, "Food");
    }

    @Test
    void getCategory() {
        Category category = new Category("1", CategoryType.EXPENSE, "Food");
        when(realFacade.getCategory("1")).thenReturn(category);
        Category getCategory = financeFacadeProxy.getCategory("1");
        assertEquals(category, getCategory);
        verify(realFacade, times(1)).getCategory("1");
    }

    @Test
    void getCategory_NotFound(){
        when(realFacade.getCategory("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.getCategory("1"));
        verify(realFacade, times(1)).getCategory("1");
    }

    @Test
    void getAllCategories() {
        financeFacadeProxy.getAllCategories();
        verify(realFacade, times(1)).getAllCategories();
    }

    @Test
    void updateCategory() {
        Category category = new Category("1", CategoryType.EXPENSE, "Updated");
        when(realFacade.updateCategory("1", "Updated")).thenReturn(category);
        Category updatedCategory = financeFacadeProxy.updateCategory("1", "Updated");
        assertEquals(category, updatedCategory);
        verify(realFacade, times(1)).updateCategory("1", "Updated");
    }

    @Test
    void updateCategory_NotFound(){
        when(realFacade.updateCategory("1", "Updated")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.updateCategory("1", "Updated"));
        verify(realFacade, times(1)).updateCategory("1", "Updated");
    }

    @Test
    void deleteCategory() {
        financeFacadeProxy.deleteCategory("1");
        verify(realFacade, times(1)).deleteCategory("1");
    }
    @Test
    void deleteCategory_NotFound(){
        doThrow(new NoSuchElementException()).when(realFacade).deleteCategory("1");
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.deleteCategory("1"));
        verify(realFacade, times(1)).deleteCategory("1");
    }

    @Test
    void createOperation() {
        Operation operation = new Operation("1", OperationType.INCOME, "1", 100, LocalDate.now(), "Test", "1");
        when(realFacade.createOperation("1", OperationType.INCOME, "1", 100, LocalDate.now(), "Test", "1")).thenReturn(operation);
        Operation createdOperation = financeFacadeProxy.createOperation("1", OperationType.INCOME, "1", 100, LocalDate.now(), "Test", "1");
        assertEquals(operation, createdOperation);
        verify(realFacade, times(1)).createOperation("1", OperationType.INCOME, "1", 100, LocalDate.now(), "Test", "1");
    }

    @Test
    void getOperation() {
        Operation operation = new Operation("1", OperationType.INCOME, "1", 100, LocalDate.now(), "Test", "1");
        when(realFacade.getOperation("1")).thenReturn(operation);
        Operation getOperation = financeFacadeProxy.getOperation("1");
        assertEquals(operation, getOperation);
        verify(realFacade, times(1)).getOperation("1");
    }

    @Test
    void getOperation_NotFound(){
        when(realFacade.getOperation("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.getOperation("1"));
        verify(realFacade, times(1)).getOperation("1");
    }

    @Test
    void updateOperation() {
        Operation operation = new Operation("1", OperationType.INCOME, "1", 200, LocalDate.now(), "Updated", "1");
        when(realFacade.updateOperation("1", 200.0, "Updated")).thenReturn(operation);
        Operation updatedOperation = financeFacadeProxy.updateOperation("1", 200.0, "Updated");
        assertEquals(operation, updatedOperation);
        verify(realFacade, times(1)).updateOperation("1", 200.0, "Updated");
    }

    @Test
    void updateOperation_NotFound(){
        when(realFacade.updateOperation("1", 200.0, "Updated")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.updateOperation("1", 200.0, "Updated"));
        verify(realFacade, times(1)).updateOperation("1", 200.0, "Updated");
    }

    @Test
    void deleteOperation() {
        financeFacadeProxy.deleteOperation("1");
        verify(realFacade, times(1)).deleteOperation("1");
    }

    @Test
    void deleteOperation_NotFound(){
        doThrow(new NoSuchElementException()).when(realFacade).deleteOperation("1");
        assertThrows(NoSuchElementException.class, () -> financeFacadeProxy.deleteOperation("1"));
        verify(realFacade, times(1)).deleteOperation("1");
    }

    @Test
    void createInitialData() {
        financeFacadeProxy.createInitialData();
        verify(realFacade, times(1)).createInitialData();
    }

    @Test
    void performAnalysis() {
        LocalDate from = LocalDate.now();
        LocalDate to = LocalDate.now().plusDays(1);
        AnalyticsStrategy strategy = mock(AnalyticsStrategy.class);
        financeFacadeProxy.performAnalysis(strategy, from, to);
        verify(realFacade, times(1)).performAnalysis(strategy, from, to);
    }

    @Test
    void exportData() {
        DataVisitor visitor = mock(DataVisitor.class);
        String filePath = "test.txt";
        financeFacadeProxy.exportData(visitor, filePath);
        verify(realFacade, times(1)).exportData(visitor, filePath);
    }

    @Test
    void importBankAccounts() {
        List<BankAccountDto> bankAccountDtos = new ArrayList<>();
        financeFacadeProxy.importBankAccounts(bankAccountDtos);
        verify(realFacade, times(1)).importBankAccounts(bankAccountDtos);
    }

    @Test
    void importCategories() {
        List<CategoryDto> categoryDtos = new ArrayList<>();
        financeFacadeProxy.importCategories(categoryDtos);
        verify(realFacade, times(1)).importCategories(categoryDtos);
    }

    @Test
    void importOperations() {
        List<OperationDto> operationDtos = new ArrayList<>();
        financeFacadeProxy.importOperations(operationDtos);
        verify(realFacade, times(1)).importOperations(operationDtos);
    }
}