package ede.hse.sd.application;

import ede.hse.sd.facade.FinanceFacade;
import java.util.HashMap;
import java.util.Map;
import ede.hse.sd.application.action.*;
import ede.hse.sd.facade.FinanceFacadeInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    private final FinanceFacadeInterface financeFacade;
    private final ConsoleInputService inputService;
    private final ConsoleOutputService outputService;
    private final Map<Integer, BaseAction> actions;

    @Autowired
    public ApplicationService(FinanceFacadeInterface financeFacade, ConsoleInputService inputService,
                              ConsoleOutputService outputService, ImportExportAction importExportAction) { //Добавил ImportExport
        this.financeFacade = financeFacade;
        this.inputService = inputService;
        this.outputService = outputService;

        actions = new HashMap<>(); // Я сделал Хэш-мапу вместо Switch-case, как Вы и говорили :)
        actions.put(1, new CreateBankAccountAction(financeFacade, inputService, outputService));
        actions.put(2, new ListBankAccountsAction(financeFacade, inputService, outputService));
        actions.put(3, new UpdateBankAccountAction(financeFacade, inputService, outputService));
        actions.put(4, new DeleteBankAccountAction(financeFacade, inputService, outputService));
        actions.put(5, new CreateCategoryAction(financeFacade, inputService, outputService));
        actions.put(6, new ListCategoriesAction(financeFacade, inputService, outputService));
        actions.put(7, new UpdateCategoryAction(financeFacade, inputService, outputService));
        actions.put(8, new DeleteCategoryAction(financeFacade, inputService, outputService));
        actions.put(9, new CreateOperationAction(financeFacade, inputService, outputService));
        actions.put(10, new ListOperationsAction(financeFacade, inputService, outputService));
        actions.put(11, new UpdateOperationAction(financeFacade, inputService, outputService));
        actions.put(12, new DeleteOperationAction(financeFacade, inputService, outputService));
        actions.put(13, new AnalyticsAction(financeFacade, inputService, outputService));
        actions.put(14, importExportAction);

    }

    public void run() {
        //financeFacade.createInitialData();
        while (true) {
            outputService.printMenu();
            int choice = inputService.readInt("");
            System.out.println();
            BaseAction action = actions.get(choice);
            if (action != null) {
                action.execute();
            } else if (choice == 0) {
                outputService.printMessage("Exiting...");
                return;
            } else {
                outputService.printMessage("Invalid choice. Please try again.");
            }
        }
    }
}