package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;

import java.util.List;

public class ListBankAccountsAction extends BaseAction{
    private List<BankAccount> accounts;
    public ListBankAccountsAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() {}

    @Override
    protected void process() {
        accounts = financeFacade.getAllBankAccounts();
    }

    @Override
    protected void showOutput() {
        if (accounts.isEmpty()) {
            outputService.printMessage("No bank accounts found.");
            return;
        }
        outputService.printMessage("Bank Accounts:");
        for (BankAccount account : accounts) {
            outputService.printMessage(account.toString());
        }
    }
}