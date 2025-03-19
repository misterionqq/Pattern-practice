package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacade;

import java.util.NoSuchElementException;

public class DeleteCategoryAction extends BaseAction{
    private String id;
    public DeleteCategoryAction(FinanceFacade financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws NoSuchElementException{
        id = inputService.readString("Enter category ID to delete: ");
    }

    @Override
    protected void process() throws NoSuchElementException{
        financeFacade.deleteCategory(id);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Category deleted successfully.");
    }
}