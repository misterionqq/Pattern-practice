package ede.hse.sd.facade;

import ede.hse.sd.analytics.AnalyticsStrategy;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.export.DataVisitor;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import ede.hse.sd.service.BankAccountService;
import ede.hse.sd.service.CategoryService;
import ede.hse.sd.service.OperationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FinanceFacadeTest {

    private FinanceFacade financeFacade;

    @Mock
    private BankAccountService bankAccountService;

    @Mock
    private CategoryService categoryService;

    @Mock
    private OperationService operationService;

    @Mock
    private DataVisitor dataVisitor;

    @Mock
    private AnalyticsStrategy analyticsStrategy;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        financeFacade = new FinanceFacade(bankAccountService, categoryService, operationService);
    }

    @Test
    void createBankAccount() {
        BankAccount account = new BankAccount("1", "Test", 100);
        when(bankAccountService.createAccount("1", "Test", 100)).thenReturn(account);
        BankAccount createdAccount = financeFacade.createBankAccount("1", "Test", 100);
        assertEquals(account, createdAccount);
    }
    @Test
    void getBankAccount() {
        BankAccount account = new BankAccount("1", "Test", 100);
        when(bankAccountService.getAccount("1")).thenReturn(account);
        BankAccount getAccount = financeFacade.getBankAccount("1");
        assertEquals(account, getAccount);
    }

    @Test
    void getBankAccount_NotFound(){
        when(bankAccountService.getAccount("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacade.getBankAccount("1"));
    }
    @Test
    void getAllBankAccounts() {
        BankAccount account1 = new BankAccount("1", "Test1", 100);
        BankAccount account2 = new BankAccount("2", "Test2", 200);
        List<BankAccount> accounts = Arrays.asList(account1, account2);
        when(bankAccountService.getAllAccounts()).thenReturn(accounts);
        List<BankAccount> getAccounts = financeFacade.getAllBankAccounts();
        assertEquals(accounts, getAccounts);
        assertEquals(2, accounts.size());
    }
    @Test
    void updateBankAccount() {
        BankAccount updatedAccount = new BankAccount("1", "TestUpdate", 1000);
        when(bankAccountService.updateAccount("1", "TestUpdate", 1000.0)).thenReturn(updatedAccount);
        BankAccount result = financeFacade.updateBankAccount("1", "TestUpdate", 1000.0);
        assertEquals(updatedAccount, result);
    }

    @Test
    void updateBankAccount_NotFound(){
        when(bankAccountService.updateAccount("1", "TestUpdate", 1000.0)).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacade.updateBankAccount("1", "TestUpdate", 1000.0));
    }
    @Test
    void deleteBankAccount() {
        financeFacade.deleteBankAccount("1");
        verify(bankAccountService, times(1)).deleteAccount("1");
    }

    @Test
    void deleteBankAccount_NotFound(){
        doThrow(new NoSuchElementException()).when(bankAccountService).deleteAccount("1");
        assertThrows(NoSuchElementException.class, () -> financeFacade.deleteBankAccount("1"));
    }

    @Test
    void createCategory() {
        Category category = new Category("1", CategoryType.EXPENSE, "Food");
        when(categoryService.createCategory("1", CategoryType.EXPENSE, "Food")).thenReturn(category);
        Category createdCategory = financeFacade.createCategory("1", CategoryType.EXPENSE, "Food");
        assertEquals(category, createdCategory);
    }
    @Test
    void getCategory() {
        Category category = new Category("1", CategoryType.EXPENSE, "Food");
        when(categoryService.getCategory("1")).thenReturn(category);
        Category getCategory = financeFacade.getCategory("1");
        assertEquals(category, getCategory);
    }

    @Test
    void getCategory_NotFound(){
        when(categoryService.getCategory("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacade.getCategory("1"));
    }
    @Test
    void getAllCategories() {
        Category category1 = new Category("1", CategoryType.EXPENSE, "Food");
        Category category2 = new Category("2", CategoryType.INCOME, "Salary");
        List<Category> categories = Arrays.asList(category1, category2);
        when(categoryService.getAllCategories()).thenReturn(categories);
        List<Category> getCategories = financeFacade.getAllCategories();
        assertEquals(categories, getCategories);
        assertEquals(2, categories.size());
    }
    @Test
    void updateCategory() {
        Category updatedCategory = new Category("1", CategoryType.EXPENSE, "Updated");
        when(categoryService.updateCategory("1", "Updated")).thenReturn(updatedCategory);
        Category result = financeFacade.updateCategory("1", "Updated");
        assertEquals(updatedCategory, result);
    }

    @Test
    void updateCategory_NotFound(){
        when(categoryService.updateCategory("1", "TestUpdate")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacade.updateCategory("1", "TestUpdate"));
    }

    @Test
    void deleteCategory() {
        financeFacade.deleteCategory("1");
        verify(categoryService, times(1)).deleteCategory("1");
    }

    @Test
    void deleteCategory_NotFound(){
        doThrow(new NoSuchElementException()).when(categoryService).deleteCategory("1");
        assertThrows(NoSuchElementException.class, () -> financeFacade.deleteCategory("1"));
    }

    @Test
    void createOperation() {
        Operation operation = new Operation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1");
        when(operationService.createOperation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1")).thenReturn(operation);
        Operation createdOperation = financeFacade.createOperation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1");
        assertEquals(operation, createdOperation);
    }
    @Test
    void getOperation() {
        Operation operation = new Operation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1");
        when(operationService.getOperation("1")).thenReturn(operation);
        Operation getOperation = financeFacade.getOperation("1");
        assertEquals(operation, getOperation);
    }

    @Test
    void getOperation_NotFound(){
        when(operationService.getOperation("1")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacade.getOperation("1"));
    }
    @Test
    void getAllOperations() {
        Operation operation1 = new Operation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test1", "1");
        Operation operation2 = new Operation("2", OperationType.INCOME, "1", 50.0, LocalDate.now(), "Test2", "1");
        List<Operation> operations = Arrays.asList(operation1, operation2);
        when(operationService.getAllOperations()).thenReturn(operations);
        List<Operation> getOperations = financeFacade.getAllOperations();
        assertEquals(operations, getOperations);
        assertEquals(2, operations.size());
    }
    @Test
    void updateOperation() {
        Operation updatedOperation = new Operation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Updated", "1");
        when(operationService.updateOperation("1", 50.0, "Updated")).thenReturn(updatedOperation);
        Operation result = financeFacade.updateOperation("1", 50.0, "Updated");
        assertEquals(updatedOperation, result);
    }

    @Test
    void updateOperation_NotFound(){
        when(operationService.updateOperation("1", 50.0, "Updated")).thenThrow(new NoSuchElementException());
        assertThrows(NoSuchElementException.class, () -> financeFacade.updateOperation("1", 50.0, "Updated"));
    }

    @Test
    void deleteOperation() {
        financeFacade.deleteOperation("1");
        verify(operationService, times(1)).deleteOperation("1");
    }
    @Test
    void deleteOperation_NotFound(){
        doThrow(new NoSuchElementException()).when(operationService).deleteOperation("1");
        assertThrows(NoSuchElementException.class, () -> financeFacade.deleteOperation("1"));
    }

    @Test
    void performAnalysis() {
        LocalDate from = LocalDate.now().minusDays(1);
        LocalDate to = LocalDate.now();
        List<Operation> operations = new ArrayList<>();
        when(operationService.getAllOperations()).thenReturn(operations);
        String result = "TestResult";
        when(analyticsStrategy.analyze(operations, from, to)).thenReturn(result);
        String analyze = financeFacade.performAnalysis(analyticsStrategy, from, to);
        assertEquals(result, analyze);
    }

    @Test
    void exportData() {
        BankAccount account = new BankAccount("1", "Test Account", 100.0);
        Category category = new Category("1", CategoryType.EXPENSE, "Food");
        Operation operation = new Operation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1");

        when(bankAccountService.getAllAccounts()).thenReturn(List.of(account));
        when(categoryService.getAllCategories()).thenReturn(List.of(category));
        when(operationService.getAllOperations()).thenReturn(List.of(operation));

        financeFacade.exportData(dataVisitor, "test.csv");

        verify(dataVisitor).visit(any(DataDto.class), eq("test.csv"));
    }

    @Test
    void importBankAccounts() {
        List<BankAccountDto> bankAccountDtos = new ArrayList<>();
        BankAccountDto bankAccountDto = new BankAccountDto("1", "Test", 100);
        bankAccountDtos.add(bankAccountDto);
        financeFacade.importBankAccounts(bankAccountDtos);
        verify(bankAccountService, times(1)).createAccount("1", "Test", 100);
    }

    @Test
    void importCategories() {
        List<CategoryDto> categoryDtos = new ArrayList<>();
        CategoryDto categoryDto = new CategoryDto("1", CategoryType.EXPENSE, "Food");
        categoryDtos.add(categoryDto);
        financeFacade.importCategories(categoryDtos);
        verify(categoryService, times(1)).createCategory("1", CategoryType.EXPENSE, "Food");
    }

    @Test
    void importOperations() {
        List<OperationDto> operationDtos = new ArrayList<>();
        OperationDto operationDto = new OperationDto("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1");
        operationDtos.add(operationDto);
        financeFacade.importOperations(operationDtos);
        verify(operationService, times(1)).createOperation("1", OperationType.EXPENSE, "1", 50.0, LocalDate.now(), "Test", "1");
    }
}