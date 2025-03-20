package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.operation.Operation;

import java.util.List;
public class ListOperationsAction extends BaseAction{
    private List<Operation> operations;
    public ListOperationsAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() {}

    @Override
    protected void process() {
        operations = financeFacade.getAllOperations();
    }

    @Override
    protected void showOutput() {
        if (operations.isEmpty()) {
            outputService.printMessage("No operations found.");
            return;
        }
        outputService.printMessage("Operations:");
        for (Operation operation : operations) {
            outputService.printMessage(operation.toString());
        }
    }
}