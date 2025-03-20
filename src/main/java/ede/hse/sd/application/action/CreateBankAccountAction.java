package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;

public class CreateBankAccountAction extends BaseAction {
    private String id;
    private String name;
    private double balance;

    public CreateBankAccountAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() {
        id = inputService.readString("Enter account ID: ");
        name = inputService.readString("Enter account name: ");
        balance = inputService.readDouble("Enter initial balance: ");
    }

    @Override
    protected void process() {
        financeFacade.createBankAccount(id, name, balance);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Account created successfully.");
    }
}