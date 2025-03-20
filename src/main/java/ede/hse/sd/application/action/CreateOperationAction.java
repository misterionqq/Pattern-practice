package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
public class CreateOperationAction extends BaseAction{
    private String id;
    private OperationType type;
    private String bankAccountId;
    private double amount;
    private LocalDate date;
    private String description;
    private String categoryId;
    public CreateOperationAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() throws IllegalArgumentException, NoSuchElementException{
        id = inputService.readString("Enter operation ID: ");
        type = OperationType.valueOf(inputService.readString("Enter operation type (INCOME/EXPENSE): ").toUpperCase());
        bankAccountId = inputService.readString("Enter bank account ID: ");
        amount = inputService.readDouble("Enter amount: ");
        date = null;
        while (date == null) {
            try {
                date = LocalDate.parse(inputService.readString("Enter operation date (YYYY-MM-DD): "), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                outputService.printMessage("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        description = inputService.readString("Enter description (optional): ");
        categoryId = inputService.readString("Enter category ID: ");
    }

    @Override
    protected void process() throws NoSuchElementException{
        financeFacade.createOperation(id, type, bankAccountId, amount, date, description, categoryId);
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Operation created successfully");
    }
}