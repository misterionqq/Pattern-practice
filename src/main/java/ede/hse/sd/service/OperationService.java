package ede.hse.sd.service;

import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class OperationService {
    private final List<Operation> operations;
    private final BankAccountService bankAccountService;
    private final CategoryService categoryService;

    public OperationService(BankAccountService bankAccountService, CategoryService categoryService) {
        this.operations = new ArrayList<>();
        this.bankAccountService = bankAccountService;
        this.categoryService = categoryService;
    }

    public Operation createOperation(String id, OperationType type, String bankAccountId,
                                     double amount, LocalDate date, String description, String categoryId) {

        BankAccount account = bankAccountService.getAccount(bankAccountId);
        Category category = categoryService.getCategory(categoryId);

        Operation operation = new Operation(id, type, bankAccountId, amount, date, description, categoryId);
        operations.add(operation);

        // Update account balance
        if (type == OperationType.INCOME) {
            account.setBalance(account.getBalance() + amount);
        } else {
            account.setBalance(account.getBalance() - amount);
        }

        return operation;
    }

    public Operation getOperation(String id) {
        return operations.stream()
                .filter(operation -> operation.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Operation not found with id: " + id));
    }

    public List<Operation> getAllOperations() {
        return new ArrayList<>(operations);
    }

    public Operation updateOperation(String id, Double newAmount, String newDescription) {
        Operation operation = getOperation(id);

        //Reverse old operation's effect
        BankAccount oldAccount = bankAccountService.getAccount(operation.getBankAccountId());
        if (operation.getType() == OperationType.INCOME) {
            oldAccount.setBalance(oldAccount.getBalance() - operation.getAmount());
        } else {
            oldAccount.setBalance(oldAccount.getBalance() + operation.getAmount());
        }

        // Apply updates, handling nulls carefully.
        if (newAmount != null) {
            operation.setAmount(newAmount);
        }
        if (newDescription != null) {
            operation.setDescription(newDescription);
        }


        //Apply new operation's effect
        BankAccount newAccount = bankAccountService.getAccount(operation.getBankAccountId()); //Could be same
        if (operation.getType() == OperationType.INCOME) {
            newAccount.setBalance(newAccount.getBalance() + operation.getAmount());
        } else {
            newAccount.setBalance(newAccount.getBalance() - operation.getAmount());
        }
        return operation;
    }

    public void deleteOperation(String id) {
        Operation operation = getOperation(id); // Reuse getOperation

        //Reverse old operation's effect
        BankAccount oldAccount = bankAccountService.getAccount(operation.getBankAccountId());
        if (operation.getType() == OperationType.INCOME) {
            oldAccount.setBalance(oldAccount.getBalance() - operation.getAmount());
        } else {
            oldAccount.setBalance(oldAccount.getBalance() + operation.getAmount());
        }

        operations.remove(operation);
    }
}