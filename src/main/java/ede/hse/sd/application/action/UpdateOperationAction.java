package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;

import ede.hse.sd.operation.Operation;
import java.util.NoSuchElementException;

public class UpdateOperationAction extends BaseAction{
    private String id;
    private Operation operation;
    private Double newAmount;
    private String newDescription;
    public UpdateOperationAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws NoSuchElementException{
        id = inputService.readString("Enter the ID of the operation to update: ");
        operation = financeFacade.getOperation(id);
        outputService.printMessage("Current details: " + operation);
        String amountStr = inputService.readString("Enter new amount (leave blank to keep current): ");
        newAmount = null;
        if (!amountStr.isBlank()) {
            newAmount = Double.parseDouble(amountStr);
        }
        newDescription = inputService.readString("Enter new description (leave blank to keep current): ");
    }

    @Override
    protected void process() throws NoSuchElementException{
        financeFacade.updateOperation(id, newAmount, newDescription);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Operation updated successfully.");
    }
}