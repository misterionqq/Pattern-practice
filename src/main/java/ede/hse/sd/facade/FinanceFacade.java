package ede.hse.sd.facade;

import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import ede.hse.sd.service.BankAccountService;
import ede.hse.sd.service.CategoryService;
import ede.hse.sd.service.OperationService;
import ede.hse.sd.analytics.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.export.DataVisitor;
import ede.hse.sd.operation.Operation;

import java.util.List;
import java.util.stream.Collectors;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Service
@Primary
public class FinanceFacade implements FinanceFacadeInterface {
    private final BankAccountService bankAccountService;
    private final CategoryService categoryService;
    private final OperationService operationService;

    @Autowired
    public FinanceFacade(BankAccountService bankAccountService, CategoryService categoryService, OperationService operationService) {
        this.bankAccountService = bankAccountService;
        this.categoryService = categoryService;
        this.operationService = operationService;
    }

    @Override
    public BankAccount createBankAccount(String id, String name, double initialBalance) {
        return bankAccountService.createAccount(id, name, initialBalance);
    }
    @Override
    public BankAccount getBankAccount(String id) throws NoSuchElementException{
        return bankAccountService.getAccount(id);
    }
    @Override
    public List<BankAccount> getAllBankAccounts() {
        return bankAccountService.getAllAccounts();
    }
    @Override
    public BankAccount updateBankAccount(String id, String newName, Double newBalance) throws NoSuchElementException{
        return bankAccountService.updateAccount(id, newName, newBalance);
    }
    @Override
    public void deleteBankAccount(String id) throws NoSuchElementException{
        bankAccountService.deleteAccount(id);
    }

    @Override
    public Category createCategory(String id, CategoryType type, String name) {
        return categoryService.createCategory(id, type, name);
    }
    @Override
    public Category getCategory(String id) throws NoSuchElementException{
        return categoryService.getCategory(id);
    }
    @Override
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }
    @Override
    public Category updateCategory(String id, String newName) throws NoSuchElementException{
        return categoryService.updateCategory(id, newName);
    }
    @Override
    public void deleteCategory(String id) throws NoSuchElementException {
        categoryService.deleteCategory(id);
    }

    @Override
    public Operation createOperation(String id, OperationType type, String bankAccountId,
                                     double amount, LocalDate date, String description, String categoryId)
            throws NoSuchElementException{
        return operationService.createOperation(id, type, bankAccountId, amount, date, description, categoryId);
    }
    @Override
    public Operation getOperation(String id) throws NoSuchElementException{
        return operationService.getOperation(id);
    }
    @Override
    public List<Operation> getAllOperations() {
        return operationService.getAllOperations();
    }
    @Override
    public Operation updateOperation(String id, Double newAmount, String newDescription) throws NoSuchElementException{
        return operationService.updateOperation(id, newAmount, newDescription);
    }
    @Override
    public void deleteOperation(String id) throws NoSuchElementException{
        operationService.deleteOperation(id);
    }

    @Override
    public void createInitialData() {
        createCategory("cat1", CategoryType.EXPENSE, "Food");
        createCategory("cat2", CategoryType.EXPENSE, "Transport");
        createCategory("cat3", CategoryType.INCOME, "Salary");

        createBankAccount("acc1", "Main Account", 1000.0);
        createBankAccount("acc2", "Savings Account", 5000.0);
    }

    @Override
    public String performAnalysis(AnalyticsStrategy strategy, LocalDate from, LocalDate to) {
        List<Operation> operations = getAllOperations();
        return strategy.analyze(operations, from, to);
    }

    @Override
    public void exportData(DataVisitor visitor, String filePath) {
        List<BankAccountDto> bankAccountDtos = getAllBankAccounts().stream()
                .map(account -> new BankAccountDto(account.getId(), account.getName(), account.getBalance()))
                .collect(Collectors.toList());

        List<CategoryDto> categoryDtos = getAllCategories().stream()
                .map(category -> new CategoryDto(category.getId(), category.getType(), category.getName()))
                .collect(Collectors.toList());

        List<OperationDto> operationDtos = getAllOperations().stream()
                .map(operation -> new OperationDto(operation.getId(), operation.getType(), operation.getBankAccountId(),
                        operation.getAmount(), operation.getDate(), operation.getDescription(), operation.getCategoryId()))
                .collect(Collectors.toList());

        DataDto dataDto = new DataDto(bankAccountDtos, categoryDtos, operationDtos);
        visitor.visit(dataDto, filePath);
    }
    @Override
    public List<BankAccountDto> importBankAccounts(List<BankAccountDto> bankAccountDtos){
        for (BankAccountDto bankAccountDto : bankAccountDtos){
            bankAccountService.createAccount(bankAccountDto.id, bankAccountDto.name, bankAccountDto.balance);
        }
        return bankAccountDtos;
    }
    @Override
    public List<CategoryDto> importCategories(List<CategoryDto> categoryDtos){
        for (CategoryDto categoryDto : categoryDtos){
            categoryService.createCategory(categoryDto.id, categoryDto.type, categoryDto.name);
        }
        return categoryDtos;
    }
    @Override
    public List<OperationDto> importOperations(List<OperationDto> operationDtos){
        for (OperationDto operationDto : operationDtos){
            operationService.createOperation(operationDto.id, operationDto.type, operationDto.bankAccountId,
                    operationDto.amount, operationDto.date, operationDto.description, operationDto.categoryId);
        }
        return operationDtos;
    }
}