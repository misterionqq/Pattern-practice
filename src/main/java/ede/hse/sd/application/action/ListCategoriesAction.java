package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.category.Category;

import java.util.List;

public class ListCategoriesAction extends BaseAction{
    private List<Category> categories;

    public ListCategoriesAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() {}

    @Override
    protected void process() {
        categories = financeFacade.getAllCategories();
    }

    @Override
    protected void showOutput() {
        if (categories.isEmpty()) {
            outputService.printMessage("No categories found.");
            return;
        }
        outputService.printMessage("Categories:");
        for (Category category : categories) {
            outputService.printMessage(category.toString());
        }
    }
}