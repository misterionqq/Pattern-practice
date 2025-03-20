package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;

import java.util.NoSuchElementException;

public class DeleteBankAccountAction extends BaseAction{
    private String id;
    public DeleteBankAccountAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws NoSuchElementException {
        id = inputService.readString("Enter account ID to delete: ");
    }

    @Override
    protected void process() throws NoSuchElementException{
        financeFacade.deleteBankAccount(id);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Account deleted successfully.");
    }
}