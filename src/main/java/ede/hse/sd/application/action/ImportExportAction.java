package ede.hse.sd.application.action;

import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.export.CsvDataVisitor;
import ede.hse.sd.export.JsonDataVisitor;
import ede.hse.sd.export.YamlDataVisitor;
import ede.hse.sd.facade.FinanceFacadeInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ede.hse.sd.application.action.dataImport.*;

@Component
public class ImportExportAction extends BaseAction {
    private final CsvDataVisitor csvDataVisitor;
    private final JsonDataVisitor jsonDataVisitor;
    private final YamlDataVisitor yamlDataVisitor;

    @Autowired
    public ImportExportAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService,
                              ConsoleOutputService outputService, CsvDataVisitor csvDataVisitor,
                              JsonDataVisitor jsonDataVisitor, YamlDataVisitor yamlDataVisitor) {
        super(financeFacade, inputService, outputService);
        this.csvDataVisitor = csvDataVisitor;
        this.jsonDataVisitor = jsonDataVisitor;
        this.yamlDataVisitor = yamlDataVisitor;
    }
    @Override
    protected void getInput() {
    }

    @Override
    protected void process() {
        outputService.printMessage("\nImport/Export Menu:");
        outputService.printMessage("1. Export to CSV");
        outputService.printMessage("2. Export to JSON");
        outputService.printMessage("3. Export to YAML");
        outputService.printMessage("4. Import from CSV");
        outputService.printMessage("5. Import from JSON");
        outputService.printMessage("6. Import from YAML");
        outputService.printMessage("0. Back to Main Menu");

        int choice = inputService.readInt("Enter your choice: ");
        String filePath;
        switch (choice) {
            case 1:
                filePath = inputService.readString("Enter file path for CSV export: ");
                financeFacade.exportData(csvDataVisitor, filePath);
                break;
            case 2:
                filePath = inputService.readString("Enter file path for JSON export: ");
                financeFacade.exportData(jsonDataVisitor, filePath);
                break;
            case 3:
                filePath = inputService.readString("Enter file path for YAML export: ");
                financeFacade.exportData(yamlDataVisitor, filePath);
                break;
            case 4:
                filePath = inputService.readString("Enter file path for CSV import: ");
                new CsvImporter(financeFacade, outputService).importData(filePath);
                break;
            case 5:
                filePath = inputService.readString("Enter file path for JSON import: ");
                new JsonImporter(financeFacade, outputService).importData(filePath);
                break;
            case 6:
                filePath = inputService.readString("Enter file path for YAML import: ");
                new YamlImporter(financeFacade, outputService).importData(filePath);
                break;
            case 0:
                return;
            default:
                outputService.printMessage("Invalid choice.");
        }
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Operation completed.");
    }
}

