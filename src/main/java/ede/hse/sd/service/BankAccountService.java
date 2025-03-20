package ede.hse.sd.service;

import ede.hse.sd.bank.BankAccount;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class BankAccountService {
    private final List<BankAccount> accounts;

    public BankAccountService() {
        this.accounts = new ArrayList<>();
    }

    public BankAccount createAccount(String id, String name, double initialBalance) {
        BankAccount account = new BankAccount(id, name, initialBalance);
        accounts.add(account);
        return account;
    }

    public BankAccount getAccount(String id) {
        return accounts.stream()
                .filter(account -> account.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Account not found with id: " + id));
    }

    public List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts);
    }


    public BankAccount updateAccount(String id, String newName, Double newBalance) {
        BankAccount account = getAccount(id);
        if (newName != null && !newName.isBlank()) {
            account.setName(newName);
        }
        if (newBalance != null) {
            account.setBalance(newBalance);
        }

        return account;
    }

    public void deleteAccount(String id) {
        BankAccount account = getAccount(id);
        accounts.remove(account);
    }
}