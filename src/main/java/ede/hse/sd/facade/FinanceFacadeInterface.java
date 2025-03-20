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

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

public interface FinanceFacadeInterface {
    BankAccount createBankAccount(String id, String name, double initialBalance);
    BankAccount getBankAccount(String id) throws NoSuchElementException;
    List<BankAccount> getAllBankAccounts();
    BankAccount updateBankAccount(String id, String newName, Double newBalance) throws NoSuchElementException;
    void deleteBankAccount(String id) throws NoSuchElementException;


    Category createCategory(String id, CategoryType type, String name);
    Category getCategory(String id) throws NoSuchElementException;
    List<Category> getAllCategories();
    Category updateCategory(String id, String newName) throws NoSuchElementException;
    void deleteCategory(String id) throws NoSuchElementException;


    Operation createOperation(String id, OperationType type, String bankAccountId,
                              double amount, LocalDate date, String description, String categoryId)
            throws NoSuchElementException;
    Operation getOperation(String id) throws NoSuchElementException;
    List<Operation> getAllOperations();
    Operation updateOperation(String id, Double newAmount, String newDescription) throws NoSuchElementException;
    void deleteOperation(String id) throws NoSuchElementException;


    void createInitialData();
    String performAnalysis(AnalyticsStrategy strategy, LocalDate from, LocalDate to);


    void exportData(DataVisitor visitor, String filePath);
    List<BankAccountDto> importBankAccounts(List<BankAccountDto> bankAccountDtos);
    List<CategoryDto> importCategories(List<CategoryDto> categoryDtos);
    List<OperationDto> importOperations(List<OperationDto> operationDtos);
}