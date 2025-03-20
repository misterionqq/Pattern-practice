package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;

import java.util.NoSuchElementException;

public class UpdateBankAccountAction extends BaseAction{
    private String id;
    private BankAccount account;
    private String newName;
    private Double newBalance;
    public UpdateBankAccountAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws NoSuchElementException {
        id = inputService.readString("Enter the ID of the account to update: ");
        account = financeFacade.getBankAccount(id); // Check if exists
        outputService.printMessage("Current details: " + account);
        newName = inputService.readString("Enter new account name (leave blank to keep current): ");
        String balanceStr = inputService.readString("Enter new balance (leave blank to keep current):");
        newBalance = null;
        if (!balanceStr.isBlank()) {
            newBalance = Double.parseDouble(balanceStr);
        }
    }

    @Override
    protected void process() throws NoSuchElementException{
        financeFacade.updateBankAccount(id, newName, newBalance);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Account updated successfully.");
    }
}