package ede.hse.sd.application;

import ede.hse.sd.facade.FinanceFacade;

public abstract class BaseAction {

    protected final FinanceFacade financeFacade;
    protected final ConsoleInputService inputService;
    protected final ConsoleOutputService outputService;

    protected BaseAction(FinanceFacade financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService) {
        this.financeFacade = financeFacade;
        this.inputService = inputService;
        this.outputService = outputService;
    }

    public final void execute() {
        try {
            getInput();
            process();
            showOutput();
        } catch (Exception e) {
            outputService.printMessage("Error: " + e.getMessage());
        }
    }

    protected abstract void getInput() throws Exception;
    protected abstract void process() throws Exception;
    protected abstract void showOutput() throws Exception;

}