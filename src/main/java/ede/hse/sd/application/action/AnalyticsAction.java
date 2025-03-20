package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.analytics.BalanceDifferenceStrategy;
import ede.hse.sd.analytics.CategoryGroupingStrategy;
import ede.hse.sd.analytics.OperationsCountStrategy;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AnalyticsAction extends BaseAction {

    public AnalyticsAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        super(financeFacade, inputService, outputService);
    }

    @Override
    protected void getInput() {
    }

    @Override
    protected void process() {
        outputService.printMessage("\nAnalytics Menu:");
        outputService.printMessage("1. Balance Difference");
        outputService.printMessage("2. Category Grouping");
        outputService.printMessage("3. Operations Count");
        outputService.printMessage("0. Back to Main Menu");

        int choice = inputService.readInt("Enter your choice: ");

        LocalDate from = null;
        LocalDate to = null;

        if (choice != 0) {
            while (from == null) {
                try {
                    from = LocalDate.parse(inputService.readString("Enter start date (YYYY-MM-DD): "), DateTimeFormatter.ISO_LOCAL_DATE);
                } catch (DateTimeParseException e) {
                    outputService.printMessage("Invalid date format. Please use YYYY-MM-DD.");
                }
            }
            while (to == null) {
                try {
                    to = LocalDate.parse(inputService.readString("Enter end date (YYYY-MM-DD): "), DateTimeFormatter.ISO_LOCAL_DATE);
                } catch (DateTimeParseException e) {
                    outputService.printMessage("Invalid date format. Please use YYYY-MM-DD.");
                }
            }
        }

        switch (choice) {
            case 1:
                outputService.printMessage(financeFacade.performAnalysis(new BalanceDifferenceStrategy(), from, to));
                break;
            case 2:
                outputService.printMessage(financeFacade.performAnalysis(new CategoryGroupingStrategy(), from, to));
                break;
            case 3:
                outputService.printMessage(financeFacade.performAnalysis(new OperationsCountStrategy(), from, to));
                break;
            case 0:
                return;
            default:
                outputService.printMessage("Invalid choice.");
        }
    }
    @Override
    protected void showOutput() {
    }
}