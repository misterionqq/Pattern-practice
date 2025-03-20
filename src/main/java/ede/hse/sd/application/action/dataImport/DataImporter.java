package ede.hse.sd.application.action.dataImport;

import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.dto.DataDto;

abstract class DataImporter {

    protected final FinanceFacadeInterface financeFacade;
    protected final ConsoleOutputService outputService;

    public DataImporter(FinanceFacadeInterface financeFacade, ConsoleOutputService outputService) {
        this.financeFacade = financeFacade;
        this.outputService = outputService;
    }

    public final void importData(String filePath) {
        try {
            DataDto data = readData(filePath);
            if (data != null){
                processData(data);
            }
            outputService.printMessage("Import successful.");
        } catch (Exception e) {
            outputService.printMessage("Error during import: " + e.getMessage());
        }
    }

    protected abstract DataDto readData(String filePath) throws Exception;

    protected abstract void processData(DataDto data);
}
