package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.category.Category;

import java.util.NoSuchElementException;

public class UpdateCategoryAction extends BaseAction {
    private String id;
    private String newName;
    private Category category;

    public UpdateCategoryAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws NoSuchElementException {
        id = inputService.readString("Enter the ID of the category to update: ");
        category = financeFacade.getCategory(id);
        outputService.printMessage("Current details: " + category);
        newName = inputService.readString("Enter new category name (leave blank to keep current): ");
    }

    @Override
    protected void process() throws NoSuchElementException {
        financeFacade.updateCategory(id, newName);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Category updated successfully");
    }
}
