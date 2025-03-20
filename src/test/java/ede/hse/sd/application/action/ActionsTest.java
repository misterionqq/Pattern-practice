package ede.hse.sd.application.action;

import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.export.CsvDataVisitor;
import ede.hse.sd.export.JsonDataVisitor;
import ede.hse.sd.export.YamlDataVisitor;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CreateBankAccountActionTest {

    @Mock
    private FinanceFacadeInterface financeFacade;

    @Mock
    private ConsoleInputService inputService;

    @Mock
    private ConsoleOutputService outputService;

    private CreateBankAccountAction action;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        action = new CreateBankAccountAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception {
        when(inputService.readString("Enter account ID: ")).thenReturn("1");
        when(inputService.readString("Enter account name: ")).thenReturn("Test Account");
        when(inputService.readDouble("Enter initial balance: ")).thenReturn(100.0);

        action.execute();

        verify(financeFacade).createBankAccount("1", "Test Account", 100.0);
        verify(outputService).printMessage("Account created successfully.");
    }
    @Test
    void execute_Exception() throws Exception {

        when(inputService.readString("Enter account ID: ")).thenReturn("1");
        when(inputService.readString("Enter account name: ")).thenReturn("Test Account");
        when(inputService.readDouble("Enter initial balance: ")).thenReturn(100.0);

        doThrow(new RuntimeException("Test Exception")).when(financeFacade).createBankAccount("1", "Test Account", 100.0);

        action.execute();

        verify(outputService).printMessage("Error: Test Exception");
    }

}

class ListBankAccountsActionTest {
    @Mock
    private FinanceFacadeInterface financeFacade;

    @Mock
    private ConsoleInputService inputService;

    @Mock
    private ConsoleOutputService outputService;

    private ListBankAccountsAction action;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        action = new ListBankAccountsAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success_NoAccounts() throws Exception {
        when(financeFacade.getAllBankAccounts()).thenReturn(new ArrayList<>());
        action.execute();
        verify(outputService).printMessage("No bank accounts found.");
    }

    @Test
    void execute_Success_WithAccounts() throws Exception {
        List<BankAccount> accounts = new ArrayList<>();
        accounts.add(new BankAccount("1", "Test Account 1", 100.0));
        accounts.add(new BankAccount("2", "Test Account 2", 200.0));
        when(financeFacade.getAllBankAccounts()).thenReturn(accounts);

        action.execute();

        verify(outputService).printMessage("Bank Accounts:");
        verify(outputService).printMessage("BankAccount{id='1', name='Test Account 1', balance=100.0}");
        verify(outputService).printMessage("BankAccount{id='2', name='Test Account 2', balance=200.0}");
    }
    @Test
    void execute_Exception() throws Exception{
        when(financeFacade.getAllBankAccounts()).thenThrow(new RuntimeException("Test Exception"));
        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class UpdateBankAccountActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private UpdateBankAccountAction action;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new UpdateBankAccountAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception{
        BankAccount bankAccount = new BankAccount("1", "Test", 100);
        when(inputService.readString("Enter the ID of the account to update: ")).thenReturn("1");
        when(financeFacade.getBankAccount("1")).thenReturn(bankAccount);
        when(inputService.readString("Enter new account name (leave blank to keep current): ")).thenReturn("Updated");
        when(inputService.readString("Enter new balance (leave blank to keep current):")).thenReturn("200");

        action.execute();
        verify(financeFacade).updateBankAccount("1", "Updated", 200.0);
        verify(outputService).printMessage("Account updated successfully.");

    }
    @Test
    void execute_Success_NullBalance() throws Exception{
        BankAccount bankAccount = new BankAccount("1", "Test", 100);
        when(inputService.readString("Enter the ID of the account to update: ")).thenReturn("1");
        when(financeFacade.getBankAccount("1")).thenReturn(bankAccount);
        when(inputService.readString("Enter new account name (leave blank to keep current): ")).thenReturn("Updated");
        when(inputService.readString("Enter new balance (leave blank to keep current):")).thenReturn("");

        action.execute();
        verify(financeFacade).updateBankAccount("1", "Updated", null);
        verify(outputService).printMessage("Account updated successfully.");

    }

    @Test
    void execute_NoSuchElementException() throws Exception{
        when(inputService.readString("Enter the ID of the account to update: ")).thenReturn("1");
        when(financeFacade.getBankAccount("1")).thenThrow(new NoSuchElementException());

        action.execute();
        verify(outputService).printMessage(startsWith("Error: "));
    }
    @Test
    void execute_RuntimeException() throws Exception{
        BankAccount bankAccount = new BankAccount("1", "Test", 100);
        when(inputService.readString("Enter the ID of the account to update: ")).thenReturn("1");
        when(financeFacade.getBankAccount("1")).thenReturn(bankAccount);
        when(inputService.readString("Enter new account name (leave blank to keep current): ")).thenReturn("Updated");
        when(inputService.readString("Enter new balance (leave blank to keep current):")).thenReturn("200");

        doThrow(new RuntimeException("Test Exception")).when(financeFacade).updateBankAccount("1", "Updated", 200.0);

        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }

}

class DeleteBankAccountActionTest {

    @Mock
    private FinanceFacadeInterface financeFacade;

    @Mock
    private ConsoleInputService inputService;

    @Mock
    private ConsoleOutputService outputService;

    private DeleteBankAccountAction action;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        action = new DeleteBankAccountAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception {
        when(inputService.readString("Enter account ID to delete: ")).thenReturn("1");

        action.execute();

        verify(financeFacade).deleteBankAccount("1");
        verify(outputService).printMessage("Account deleted successfully.");
    }

    @Test
    void execute_NoSuchElementException() throws Exception {
        when(inputService.readString("Enter account ID to delete: ")).thenReturn("1");
        doThrow(new NoSuchElementException()).when(financeFacade).deleteBankAccount("1");

        action.execute();

        verify(outputService).printMessage(startsWith("Error: "));
    }
    @Test
    void execute_RuntimeException() throws Exception {
        when(inputService.readString("Enter account ID to delete: ")).thenReturn("1");
        doThrow(new RuntimeException("Test Exception")).when(financeFacade).deleteBankAccount("1");

        action.execute();

        verify(outputService).printMessage("Error: Test Exception");
    }
}

class CreateCategoryActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;

    @Mock
    private ConsoleInputService inputService;

    @Mock
    private ConsoleOutputService outputService;

    private CreateCategoryAction action;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new CreateCategoryAction(financeFacade, inputService, outputService);
    }
    @Test
    void execute_Success() throws Exception{
        when(inputService.readString("Enter category ID: ")).thenReturn("1");
        when(inputService.readString("Enter category type (INCOME/EXPENSE): ")).thenReturn("EXPENSE");
        when(inputService.readString("Enter category name: ")).thenReturn("Test Category");

        action.execute();

        verify(financeFacade).createCategory("1", CategoryType.EXPENSE, "Test Category");
        verify(outputService).printMessage("Category created successfully");
    }

    @Test
    void execute_IllegalArgumentException() throws Exception{
        when(inputService.readString("Enter category ID: ")).thenReturn("1");
        when(inputService.readString("Enter category type (INCOME/EXPENSE): ")).thenReturn("INVALID");

        action.execute();
        verify(outputService).printMessage(startsWith("Error: "));
    }
    @Test
    void execute_RuntimeException() throws Exception{

        when(inputService.readString("Enter category ID: ")).thenReturn("1");
        when(inputService.readString("Enter category type (INCOME/EXPENSE): ")).thenReturn("EXPENSE");
        when(inputService.readString("Enter category name: ")).thenReturn("Test Category");

        doThrow(new RuntimeException("Test Exception")).when(financeFacade).createCategory("1", CategoryType.EXPENSE, "Test Category");
        action.execute();
        verify(outputService).printMessage("Error: Test Exception");

    }
}

class ListCategoriesActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private ListCategoriesAction action;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new ListCategoriesAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success_NoCategories() throws Exception{
        when(financeFacade.getAllCategories()).thenReturn(new ArrayList<>());
        action.execute();
        verify(outputService).printMessage("No categories found.");
    }

    @Test
    void execute_Success_WithCategories() throws Exception{
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("1", CategoryType.EXPENSE, "Test Category 1"));
        categories.add(new Category("2", CategoryType.INCOME, "Test Category 2"));

        when(financeFacade.getAllCategories()).thenReturn(categories);

        action.execute();

        verify(outputService).printMessage("Categories:");
        verify(outputService).printMessage("Category{id='1', type=EXPENSE, name='Test Category 1'}");
        verify(outputService).printMessage("Category{id='2', type=INCOME, name='Test Category 2'}");

    }

    @Test
    void execute_RuntimeException() throws Exception{
        when(financeFacade.getAllCategories()).thenThrow(new RuntimeException("Test Exception"));
        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class UpdateCategoryActionTest {
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private UpdateCategoryAction action;
    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new UpdateCategoryAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception{
        Category category = new Category("1", CategoryType.EXPENSE, "Test Category");
        when(inputService.readString("Enter the ID of the category to update: ")).thenReturn("1");
        when(financeFacade.getCategory("1")).thenReturn(category);
        when(inputService.readString("Enter new category name (leave blank to keep current): ")).thenReturn("Updated");

        action.execute();

        verify(financeFacade).updateCategory("1", "Updated");
        verify(outputService).printMessage("Category updated successfully");
    }

    @Test
    void execute_NoSuchElementException() throws Exception{
        when(inputService.readString("Enter the ID of the category to update: ")).thenReturn("1");
        when(financeFacade.getCategory("1")).thenThrow(new NoSuchElementException());

        action.execute();
        verify(outputService).printMessage(startsWith("Error: "));
    }

    @Test
    void execute_RuntimeException() throws Exception{
        Category category = new Category("1", CategoryType.EXPENSE, "Test Category");
        when(inputService.readString("Enter the ID of the category to update: ")).thenReturn("1");
        when(financeFacade.getCategory("1")).thenReturn(category);
        when(inputService.readString("Enter new category name (leave blank to keep current): ")).thenReturn("Updated");

        doThrow(new RuntimeException("Test Exception")).when(financeFacade).updateCategory("1", "Updated");

        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class DeleteCategoryActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;

    @Mock
    private ConsoleInputService inputService;

    @Mock
    private ConsoleOutputService outputService;

    private DeleteCategoryAction action;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new DeleteCategoryAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception{
        when(inputService.readString("Enter category ID to delete: ")).thenReturn("1");

        action.execute();
        verify(financeFacade).deleteCategory("1");
        verify(outputService).printMessage("Category deleted successfully.");
    }

    @Test
    void execute_NoSuchElementException() throws Exception{
        when(inputService.readString("Enter category ID to delete: ")).thenReturn("1");
        doThrow(new NoSuchElementException()).when(financeFacade).deleteCategory("1");
        action.execute();
        verify(outputService).printMessage(startsWith("Error: "));
    }

    @Test
    void execute_RuntimeException() throws Exception{
        when(inputService.readString("Enter category ID to delete: ")).thenReturn("1");
        doThrow(new RuntimeException("Test Exception")).when(financeFacade).deleteCategory("1");

        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}


class ListOperationsActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private ListOperationsAction action;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new ListOperationsAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success_NoOperations() throws Exception{
        when(financeFacade.getAllOperations()).thenReturn(new ArrayList<>());
        action.execute();
        verify(outputService).printMessage("No operations found.");
    }

    @Test
    void execute_Success_WithOperations() throws Exception{
        List<Operation> operations = new ArrayList<>();
        operations.add(new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 1), "Test", "1"));
        operations.add(new Operation("2", OperationType.EXPENSE, "1", 100.0, LocalDate.of(2024, 1, 1), "Test", "1"));

        when(financeFacade.getAllOperations()).thenReturn(operations);

        action.execute();
        verify(outputService).printMessage("Operations:");
        verify(outputService).printMessage("Operation{id='1', type=INCOME, bankAccountId='1', amount=100.0, date=2024-01-01, description='Test', categoryId='1'}");
        verify(outputService).printMessage("Operation{id='2', type=EXPENSE, bankAccountId='1', amount=100.0, date=2024-01-01, description='Test', categoryId='1'}");
    }
    @Test
    void execute_RuntimeException() throws Exception{
        when(financeFacade.getAllOperations()).thenThrow(new RuntimeException("Test Exception"));
        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class UpdateOperationActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private UpdateOperationAction action;
    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new UpdateOperationAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception{
        Operation operation = new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 1), "Test", "1");
        when(inputService.readString("Enter the ID of the operation to update: ")).thenReturn("1");
        when(financeFacade.getOperation("1")).thenReturn(operation);
        when(inputService.readString("Enter new amount (leave blank to keep current): ")).thenReturn("200");
        when(inputService.readString("Enter new description (leave blank to keep current): ")).thenReturn("Updated");

        action.execute();

        verify(financeFacade).updateOperation("1", 200.0, "Updated");
        verify(outputService).printMessage("Operation updated successfully.");
    }

    @Test
    void execute_NoSuchElementException() throws Exception{
        when(inputService.readString("Enter the ID of the operation to update: ")).thenReturn("1");
        when(financeFacade.getOperation("1")).thenThrow(new NoSuchElementException());
        action.execute();
        verify(outputService).printMessage(startsWith("Error: "));
    }
    @Test
    void execute_RuntimeException() throws Exception{
        Operation operation = new Operation("1", OperationType.INCOME, "1", 100.0, LocalDate.of(2024, 1, 1), "Test", "1");
        when(inputService.readString("Enter the ID of the operation to update: ")).thenReturn("1");
        when(financeFacade.getOperation("1")).thenReturn(operation);
        when(inputService.readString("Enter new amount (leave blank to keep current): ")).thenReturn("200");
        when(inputService.readString("Enter new description (leave blank to keep current): ")).thenReturn("Updated");

        doThrow(new RuntimeException("Test Exception")).when(financeFacade).updateOperation("1", 200.0, "Updated");

        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class DeleteOperationActionTest{
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private DeleteOperationAction action;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        action = new DeleteOperationAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_Success() throws Exception{
        when(inputService.readString("Enter operation ID to delete: ")).thenReturn("1");
        action.execute();
        verify(financeFacade).deleteOperation("1");
        verify(outputService).printMessage("Operation deleted successfully.");
    }

    @Test
    void execute_NoSuchElementException() throws Exception{
        when(inputService.readString("Enter operation ID to delete: ")).thenReturn("1");
        doThrow(new NoSuchElementException()).when(financeFacade).deleteOperation("1");
        action.execute();
        verify(outputService).printMessage(startsWith("Error: "));
    }

    @Test
    void execute_RuntimeException() throws Exception{
        when(inputService.readString("Enter operation ID to delete: ")).thenReturn("1");
        doThrow(new RuntimeException("Test Exception")).when(financeFacade).deleteOperation("1");
        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class AnalyticsActionTest {

    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;

    private AnalyticsAction action;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        action = new AnalyticsAction(financeFacade, inputService, outputService);
    }

    @Test
    void execute_BalanceDifference() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(1);
        when(inputService.readString("Enter start date (YYYY-MM-DD): ")).thenReturn("2024-01-01");
        when(inputService.readString("Enter end date (YYYY-MM-DD): ")).thenReturn("2024-01-31");
        when(financeFacade.performAnalysis(any(), any(), any())).thenReturn("Balance Difference Result");

        action.execute();

        verify(outputService).printMessage("Balance Difference Result");
    }

    @Test
    void execute_CategoryGrouping() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(2);
        when(inputService.readString("Enter start date (YYYY-MM-DD): ")).thenReturn("2024-01-01");
        when(inputService.readString("Enter end date (YYYY-MM-DD): ")).thenReturn("2024-01-31");
        when(financeFacade.performAnalysis(any(), any(), any())).thenReturn("Category Grouping Result");

        action.execute();

        verify(outputService).printMessage("Category Grouping Result");
    }

    @Test
    void execute_OperationsCount() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(3);
        when(inputService.readString("Enter start date (YYYY-MM-DD): ")).thenReturn("2024-01-01");
        when(inputService.readString("Enter end date (YYYY-MM-DD): ")).thenReturn("2024-01-31");
        when(financeFacade.performAnalysis(any(), any(), any())).thenReturn("Operations Count Result");

        action.execute();

        verify(outputService).printMessage("Operations Count Result");
    }
    @Test
    void execute_invalidDateInput_Retry() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(3);
        when(inputService.readString("Enter start date (YYYY-MM-DD): "))
                .thenReturn("invalid-date") // First attempt: invalid date
                .thenReturn("2024-01-01");    // Second attempt: valid date
        when(inputService.readString("Enter end date (YYYY-MM-DD): "))
                .thenReturn("2024-01-31");

        when(financeFacade.performAnalysis(any(), any(), any())).thenReturn("Operations Count Result");

        action.execute();

        verify(outputService).printMessage("Invalid date format. Please use YYYY-MM-DD."); // Verify error message
        verify(outputService).printMessage("Operations Count Result"); // Verify analysis is eventually performed
    }

    @Test
    void execute_BackToMainMenu() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(0);

        action.execute();
    }

    @Test
    void execute_InvalidChoice() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(99);  //Invalid Choice
        action.execute();
        verify(outputService).printMessage("Error: text");

    }
    @Test
    void execute_RuntimeException() throws Exception{
        when(inputService.readInt("Enter your choice: ")).thenReturn(1);
        when(inputService.readString("Enter start date (YYYY-MM-DD): ")).thenReturn("2024-01-01");
        when(inputService.readString("Enter end date (YYYY-MM-DD): ")).thenReturn("2024-01-31");
        when(financeFacade.performAnalysis(any(), any(), any())).thenThrow(new RuntimeException("Test Exception"));

        action.execute();
        verify(outputService).printMessage("Error: Test Exception");
    }
}

class ImportExportActionTest {
    @Mock
    private FinanceFacadeInterface financeFacade;
    @Mock
    private ConsoleInputService inputService;
    @Mock
    private ConsoleOutputService outputService;
    @Mock
    private CsvDataVisitor csvDataVisitor;
    @Mock
    private JsonDataVisitor jsonDataVisitor;
    @Mock
    private YamlDataVisitor yamlDataVisitor;


    private ImportExportAction action;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        action = new ImportExportAction(financeFacade, inputService, outputService, csvDataVisitor, jsonDataVisitor, yamlDataVisitor);
    }

    @Test
    void execute_ExportToCSV() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(1);
        when(inputService.readString("Enter file path for CSV export: ")).thenReturn("test.csv");

        action.execute();
        verify(financeFacade).exportData(csvDataVisitor, "test.csv");
        verify(outputService).printMessage("Operation completed.");
    }

    @Test
    void execute_ExportToJson() throws Exception {
        when(inputService.readInt("Enter your choice: ")).thenReturn(2);
        when(inputService.readString("Enter file path for JSON export: ")).thenReturn("test.json");

        action.execute();
        verify(financeFacade).exportData(jsonDataVisitor, "test.json");
        verify(outputService).printMessage("Operation completed.");
    }

}