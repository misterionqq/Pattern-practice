package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;

public class CreateCategoryAction extends BaseAction{
    private String id;
    private CategoryType type;
    private String name;
    public CreateCategoryAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws IllegalArgumentException{
        id = inputService.readString("Enter category ID: ");
        type = CategoryType.valueOf(inputService.readString("Enter category type (INCOME/EXPENSE): ").toUpperCase());
        name = inputService.readString("Enter category name: ");
    }

    @Override
    protected void process() {
        financeFacade.createCategory(id, type, name);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Category created successfully");
    }
}