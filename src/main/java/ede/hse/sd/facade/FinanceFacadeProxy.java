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
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

public class FinanceFacadeProxy implements FinanceFacadeInterface {
    private final FinanceFacade realFacade;
    private List<Operation> cachedOperations;
    private LocalDateTime cacheTimestamp;
    private static final long CACHE_DURATION_MINUTES = 5;

    public FinanceFacadeProxy(FinanceFacade realFacade) {
        this.realFacade = realFacade;
    }

    @Override
    public List<Operation> getAllOperations() {
        if (cachedOperations != null && cacheTimestamp != null &&
                LocalDateTime.now().minusMinutes(CACHE_DURATION_MINUTES).isBefore(cacheTimestamp)) {
            System.out.println("Returning operations from cache");
        } else {
            System.out.println("Fetching operations from real facade");
            cachedOperations = realFacade.getAllOperations();
            cacheTimestamp = LocalDateTime.now();
        }
        return cachedOperations;
    }

    @Override
    public BankAccount createBankAccount(String id, String name, double initialBalance){
        return realFacade.createBankAccount(id, name, initialBalance);
    }

    @Override
    public BankAccount getBankAccount(String id) throws NoSuchElementException {
        return realFacade.getBankAccount(id);
    }

    @Override
    public List<BankAccount> getAllBankAccounts() {
        return realFacade.getAllBankAccounts();
    }

    @Override
    public BankAccount updateBankAccount(String id, String newName, Double newBalance) throws NoSuchElementException {
        return realFacade.updateBankAccount(id, newName, newBalance);
    }

    @Override
    public void deleteBankAccount(String id) throws NoSuchElementException {
        realFacade.deleteBankAccount(id);
    }

    @Override
    public Category createCategory(String id, CategoryType type, String name) {
        return realFacade.createCategory(id, type, name);
    }

    @Override
    public Category getCategory(String id) throws NoSuchElementException {
        return realFacade.getCategory(id);
    }

    @Override
    public List<Category> getAllCategories() {
        return realFacade.getAllCategories();
    }

    @Override
    public Category updateCategory(String id, String newName) throws NoSuchElementException {
        return realFacade.updateCategory(id, newName);
    }

    @Override
    public void deleteCategory(String id) throws NoSuchElementException {
        realFacade.deleteCategory(id);
    }

    @Override
    public Operation createOperation(String id, OperationType type, String bankAccountId, double amount, LocalDate date, String description, String categoryId) throws NoSuchElementException {
        return realFacade.createOperation(id, type, bankAccountId, amount, date, description, categoryId);
    }

    @Override
    public Operation getOperation(String id) throws NoSuchElementException {
        return realFacade.getOperation(id);
    }

    @Override
    public Operation updateOperation(String id, Double newAmount, String newDescription) throws NoSuchElementException {
        return realFacade.updateOperation(id, newAmount, newDescription);
    }

    @Override
    public void deleteOperation(String id) throws NoSuchElementException {
        realFacade.deleteOperation(id);
    }

    @Override
    public void createInitialData() {
        realFacade.createInitialData();
    }

    @Override
    public String performAnalysis(AnalyticsStrategy strategy, LocalDate from, LocalDate to) {
        return realFacade.performAnalysis(strategy, from, to);
    }

    @Override
    public void exportData(DataVisitor visitor, String filePath) {
        realFacade.exportData(visitor, filePath);
    }

    @Override
    public List<BankAccountDto> importBankAccounts(List<BankAccountDto> bankAccountDtos) {
        return realFacade.importBankAccounts(bankAccountDtos);
    }

    @Override
    public List<CategoryDto> importCategories(List<CategoryDto> categoryDtos) {
        return realFacade.importCategories(categoryDtos);
    }

    @Override
    public List<OperationDto> importOperations(List<OperationDto> operationDtos) {
        return realFacade.importOperations(operationDtos);
    }
}